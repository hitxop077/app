package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import p211gr.AliKj1I;
import p211gr.RkdvoZ;
import p211gr.U080F;
import xt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class PEMUtil {
    private final String _footer1;
    private final String _footer2;
    private final String _header1;
    private final String _header2;

    public PEMUtil(String str) {
        this._header1 = "-----BEGIN " + str + "-----";
        this._header2 = "-----BEGIN X509 " + str + "-----";
        this._footer1 = "-----END " + str + "-----";
        this._footer2 = "-----END X509 " + str + "-----";
    }

    private String readLine(InputStream inputStream) throws IOException {
        int i10;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            i10 = inputStream.read();
            if (i10 == 13 || i10 == 10 || i10 < 0) {
                if (i10 < 0 || stringBuffer.length() != 0) {
                    break;
                }
            } else if (i10 != 13) {
                stringBuffer.append((char) i10);
            }
        }
        if (i10 < 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    public AliKj1I readPEMObject(InputStream inputStream) throws IOException {
        String line;
        StringBuffer stringBuffer = new StringBuffer();
        do {
            line = readLine(inputStream);
            if (line == null || line.startsWith(this._header1)) {
                break;
            }
        } while (!line.startsWith(this._header2));
        while (true) {
            String line2 = readLine(inputStream);
            if (line2 == null || line2.startsWith(this._footer1) || line2.startsWith(this._footer2)) {
                break;
            }
            stringBuffer.append(line2);
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        RkdvoZ rkdvoZUTIfLNK0 = new U080F(MY3jR.eszJ2B0a(stringBuffer.toString())).uTIfLNK0();
        if (rkdvoZUTIfLNK0 instanceof AliKj1I) {
            return (AliKj1I) rkdvoZUTIfLNK0;
        }
        throw new IOException("malformed PEM data encountered");
    }
}
