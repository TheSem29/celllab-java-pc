package android.content.res;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Resources {
    private final File resRoot;
    private final Map<Integer, String[]> idMap = new HashMap<>();
    private final Map<String, Integer> byTypeName = new HashMap<>();
    private final Map<String, String> strings = new HashMap<>();
    private final Map<String, String[]> arrays = new HashMap<>();
    private String lang = "en";

    public Resources(File resRoot) {
        this.resRoot = resRoot;
        loadPublicXml();
        setLocale("ru");
    }

    private void loadPublicXml() {
        try {
            Document doc = parse(new File(resRoot, "values/public.xml"));
            NodeList list = doc.getElementsByTagName("public");
            for (int i = 0; i < list.getLength(); i++) {
                Element el = (Element) list.item(i);
                String hs = el.getAttribute("id"); if (hs.startsWith("0x") || hs.startsWith("0X")) hs = hs.substring(2); int id = (int) Long.parseLong(hs, 16);
                String type = el.getAttribute("type");
                String name = el.getAttribute("name");
                idMap.put(id, new String[]{type, name});
                byTypeName.put(type + "/" + name, id);
            }
        } catch (Exception e) { throw new RuntimeException("Failed to load public.xml", e); }
    }

    public void setLocale(String l) {
        this.lang = l;
        strings.clear();
        arrays.clear();
        loadValuesDir(new File(resRoot, "values"));
        if (!"en".equals(l)) {
            File locDir = new File(resRoot, "values-" + l);
            if (locDir.exists()) loadValuesDir(locDir);
        }
    }
    public String getLocale() { return lang; }

    private void loadValuesDir(File dir) {
        try {
            File sf = new File(dir, "strings.xml");
            if (sf.exists()) {
                NodeList list = parse(sf).getElementsByTagName("string");
                for (int i = 0; i < list.getLength(); i++) {
                    Element e = (Element) list.item(i);
                    strings.put(e.getAttribute("name"), unescape(unquote(e.getTextContent())));
                }
            }
            File af = new File(dir, "arrays.xml");
            if (af.exists()) {
                NodeList list = parse(af).getElementsByTagName("string-array");
                for (int i = 0; i < list.getLength(); i++) {
                    Element e = (Element) list.item(i);
                    NodeList items = e.getElementsByTagName("item");
                    String[] vals = new String[items.getLength()];
                    for (int j = 0; j < vals.length; j++) vals[j] = unescape(unquote(items.item(j).getTextContent()));
                    arrays.put(e.getAttribute("name"), vals);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static Document parse(File f) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        return dbf.newDocumentBuilder().parse(f);
    }

    public String byName(String name) {
        String s = strings.get(name);
        return s != null ? s : "#" + name;
    }
    public String[] arrayByName(String name) {
        String[] a = arrays.get(name);
        return a != null ? a : new String[0];
    }
    public int getIdentifier(String name, String defType) {
        Integer id = byTypeName.get(defType + "/" + name);
        return id == null ? 0 : id;
    }

    public String getString(int id) {
        String[] info = idMap.get(id);
        if (info == null || !"string".equals(info[0])) return "#" + id;
        return byName(info[1]);
    }
    public String getString(int id, Object... args) {
        String s = getString(id);
        if (args == null || args.length == 0) return s;
        try { return String.format(Locale.US, s, args); }
        catch (Exception e) { return s; }
    }
    public CharSequence getText(int id) { return getString(id); }

    public String[] getStringArray(int id) {
        String[] info = idMap.get(id);
        if (info == null || !"array".equals(info[0])) return new String[0];
        return arrayByName(info[1]);
    }

    public String getResourceEntryName(int id) {
        String[] info = idMap.get(id);
        return info != null ? info[1] : String.valueOf(id);
    }

    public InputStream openRawResource(int id) {
        String name = getResourceEntryName(id);
        File dir = new File(resRoot, "raw");
        File[] candidates = { new File(dir, name + ".glsl"), new File(dir, name), new File(dir, name + ".wav"), new File(dir, name + ".png") };
        for (File f : candidates) if (f.exists()) {
            try { return new FileInputStream(f); } catch (IOException e) { throw new RuntimeException(e); }
        }
        throw new RuntimeException("Raw resource not found for id " + id + " name " + name);
    }

    public InputStream openDrawable(int id) {
        String name = getResourceEntryName(id);
        File f = new File(resRoot, "drawable/" + name + ".png");
        try { return new FileInputStream(f); } catch (IOException e) { throw new RuntimeException("Drawable not found: " + f, e); }
    }

    private static String unquote(String s) {
        if (s == null) return "";
        s = s.trim();
        if (s.length() >= 2 && s.charAt(0) == '"' && s.charAt(s.length() - 1) == '"') {
            return s.substring(1, s.length() - 1);
        }
        return s;
    }

    private static String unescape(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < s.length()) {
                char n = s.charAt(++i);
                if (n == 'n') sb.append('\n');
                else if (n == 't') sb.append('\t');
                else if (n == 'u' && i + 4 < s.length()) {
                    try { sb.append((char) Integer.parseInt(s.substring(i + 1, i + 5), 16)); i += 4; }
                    catch (Exception ex) { sb.append(n); }
                }
                else sb.append(n);
            } else sb.append(c);
        }
        return sb.toString().replaceAll("<[^>]+>", "");
    }

    public static class NotFoundException extends RuntimeException {
        public NotFoundException(String msg) { super(msg); }
    }
}
