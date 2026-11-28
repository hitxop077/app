package Pt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class XbU7b {
    public OutputStream aXYSYCVY;
    public String eLbhX59K;
    public InputStream eszJ2B0a;
    public int ivfTYNl;
    public Map osx7Pl0E;
    public String zDWsfFRp;

    public XbU7b(InputStream inputStream, OutputStream outputStream, String str, String str2, int i10, Map map) {
        this.eszJ2B0a = inputStream;
        this.aXYSYCVY = outputStream;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = i10;
        this.osx7Pl0E = map;
    }

    public void aXYSYCVY() throws IOException {
        byte[] bArr = new byte[16];
        System.arraycopy(UUID.randomUUID().toString().getBytes(), 0, bArr, 0, 16);
        String strAXYSYCVY = MY3jR.aXYSYCVY(bArr);
        ivfTYNl(strAXYSYCVY);
        zDWsfFRp(strAXYSYCVY);
    }

    public final void dUI84(String str, String str2) throws RFQ3AA8 {
        if (!MY3jR.aXYSYCVY(osx7Pl0E(String.valueOf(str) + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).trim().equals(str2.trim())) {
            throw new RFQ3AA8();
        }
    }

    public final Map eLbhX59K(ArrayList arrayList) {
        HashMap map = new HashMap();
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            String[] strArrSplit = ((String) arrayList.get(i10)).split(SFMiYa.COLON);
            map.put(strArrSplit[0].toLowerCase(), strArrSplit[1]);
        }
        return map;
    }

    public final void ivfTYNl(String str) {
        try {
            String rawPath = "/mqtt";
            URI uri = new URI(this.eLbhX59K);
            if (uri.getRawPath() != null && !uri.getRawPath().isEmpty()) {
                rawPath = uri.getRawPath();
                if (uri.getRawQuery() != null && !uri.getRawQuery().isEmpty()) {
                    rawPath = String.valueOf(rawPath) + "?" + uri.getRawQuery();
                }
            }
            final PrintWriter printWriter = new PrintWriter(this.aXYSYCVY);
            printWriter.print("GET " + rawPath + " HTTP/1.1\r\n");
            int i10 = this.ivfTYNl;
            if (i10 == 80 || i10 == 443) {
                printWriter.print("Host: " + this.zDWsfFRp + "\r\n");
            } else {
                printWriter.print("Host: " + this.zDWsfFRp + SFMiYa.COLON + this.ivfTYNl + "\r\n");
            }
            printWriter.print("Upgrade: websocket\r\n");
            printWriter.print("Connection: Upgrade\r\n");
            printWriter.print("Sec-WebSocket-Key: " + str + "\r\n");
            printWriter.print("Sec-WebSocket-Protocol: mqtt\r\n");
            printWriter.print("Sec-WebSocket-Version: 13\r\n");
            Map map = this.osx7Pl0E;
            if (map != null) {
                map.entrySet().forEach(new Consumer() { // from class: Pt.N1vNRFSd
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        printWriter.print(String.valueOf((String) entry.getKey()) + ": " + ((String) entry.getValue()) + "\r\n");
                    }
                });
            }
            String userInfo = uri.getUserInfo();
            if (userInfo != null) {
                printWriter.print("Authorization: Basic " + MY3jR.eszJ2B0a(userInfo) + "\r\n");
            }
            printWriter.print("\r\n");
            printWriter.flush();
        } catch (URISyntaxException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public final byte[] osx7Pl0E(String str) {
        return MessageDigest.getInstance("SHA1").digest(str.getBytes());
    }

    public final void zDWsfFRp(String str) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.eszJ2B0a));
        ArrayList arrayList = new ArrayList();
        String line = bufferedReader.readLine();
        if (line == null) {
            throw new IOException("WebSocket Response header: Invalid response from Server, It may not support WebSockets.");
        }
        while (!line.equals("")) {
            arrayList.add(line);
            line = bufferedReader.readLine();
        }
        Map mapELbhX59K = eLbhX59K(arrayList);
        String str2 = (String) mapELbhX59K.get("connection");
        if (str2 == null || str2.equalsIgnoreCase("upgrade")) {
            throw new IOException("WebSocket Response header: Incorrect connection header");
        }
        String str3 = (String) mapELbhX59K.get("upgrade");
        if (str3 == null || !str3.toLowerCase().contains("websocket")) {
            throw new IOException("WebSocket Response header: Incorrect upgrade.");
        }
        if (((String) mapELbhX59K.get("sec-websocket-protocol")) == null) {
            throw new IOException("WebSocket Response header: empty sec-websocket-protocol");
        }
        if (!mapELbhX59K.containsKey("sec-websocket-accept")) {
            throw new IOException("WebSocket Response header: Missing Sec-WebSocket-Accept");
        }
        try {
            dUI84(str, (String) mapELbhX59K.get("sec-websocket-accept"));
        } catch (RFQ3AA8 unused) {
            throw new IOException("WebSocket Response header: Incorrect Sec-WebSocket-Key");
        } catch (NoSuchAlgorithmException e10) {
            throw new IOException(e10.getMessage());
        }
    }
}
