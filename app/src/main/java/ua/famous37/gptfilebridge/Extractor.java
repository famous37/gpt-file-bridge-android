package ua.famous37.gptfilebridge;

import android.util.Xml;
import com.tom_roush.pdfbox.pdmodel.PDDocument;
import com.tom_roush.pdfbox.text.PDFTextStripper;
import org.xmlpull.v1.XmlPullParser;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.zip.*;

final class Extractor {
    static final int MAX_CHARS = 100_000, MAX_BYTES = 16 * 1024 * 1024;
    static String ext(String name) { int i=name.lastIndexOf('.'); return i<0?"":name.substring(i+1).toLowerCase(Locale.ROOT); }
    static boolean supported(String n) { return ("|txt|md|csv|tsv|json|xml|html|htm|java|kt|kts|py|js|ts|css|yaml|yml|log|ini|sh|gradle|sql|pdf|docx|epub|zip|").contains("|"+ext(n)+"|"); }
    static byte[] bytes(InputStream in,int limit) throws IOException {
        ByteArrayOutputStream out=new ByteArrayOutputStream(); byte[] b=new byte[8192]; int n;
        while((n=in.read(b))!=-1){ if(out.size()+n>limit) throw new IOException("File exceeds safety limit"); out.write(b,0,n); }
        return out.toByteArray();
    }
    static String cap(String s) { return s.length()>MAX_CHARS?s.substring(0,MAX_CHARS)+"\n[… truncated …]":s; }
    static String read(InputStream in,String name) throws Exception {
        String e=ext(name); if(!supported(name)) throw new IOException("Unsupported format");
        byte[] data=bytes(in,MAX_BYTES);
        if(e.equals("pdf")) { try(PDDocument doc=PDDocument.load(data)) { PDFTextStripper p=new PDFTextStripper(); p.setEndPage(Math.min(100,doc.getNumberOfPages())); return cap(p.getText(doc)+(doc.getNumberOfPages()>100?"\n[… first 100 pages …]":"")); } }
        if(e.equals("docx")||e.equals("epub")||e.equals("zip")) return archive(data,e);
        String s=new String(data,StandardCharsets.UTF_8); if(s.startsWith("\uFEFF")) s=s.substring(1);
        return cap(s);
    }
    static String archive(byte[] data,String type) throws Exception {
        StringBuilder out=new StringBuilder(); int count=0,total=0;
        try(ZipInputStream z=new ZipInputStream(new ByteArrayInputStream(data))) {
            ZipEntry entry;
            while((entry=z.getNextEntry())!=null) {
                if(++count>300) { out.append("\n[… archive entry limit …]"); break; }
                String n=entry.getName(), lower=n.toLowerCase(Locale.ROOT);
                if(type.equals("zip")) { out.append(n).append('\n'); breakIfOversize(out); }
                boolean extract=type.equals("docx")&&n.equals("word/document.xml")||type.equals("epub")&&(lower.endsWith(".xhtml")||lower.endsWith(".html")||lower.endsWith(".htm"));
                byte[] b=bytes(z,Math.min(2*1024*1024,MAX_BYTES-total)); total+=b.length;
                if(extract){out.append(xmlText(b,type.equals("docx"))).append("\n\n"); if(type.equals("docx")) break;}
                if(out.length()>MAX_CHARS) break;
            }
        }
        return cap(out.toString());
    }
    static void breakIfOversize(StringBuilder out) throws IOException { if(out.length()>MAX_CHARS) throw new IOException("Archive listing too long"); }
    static String xmlText(byte[] b,boolean docx) throws Exception {
        XmlPullParser p=Xml.newPullParser(); p.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES,true); p.setFeature(XmlPullParser.FEATURE_PROCESS_DOCDECL,false); p.setInput(new ByteArrayInputStream(b),null);
        StringBuilder s=new StringBuilder(); boolean inText=false; int event;
        while((event=p.next())!=XmlPullParser.END_DOCUMENT&&s.length()<MAX_CHARS){
            if(event==XmlPullParser.START_TAG&&docx&&"t".equals(p.getName())) inText=true;
            if(event==XmlPullParser.TEXT&&(!docx||inText)) s.append(p.getText());
            if(event==XmlPullParser.END_TAG){String tag=p.getName(); if("t".equals(tag))inText=false; if("p".equals(tag)||"div".equals(tag)||"br".equals(tag)||"h1".equals(tag)||"h2".equals(tag))s.append('\n');}
        } return cap(s.toString());
    }
}
