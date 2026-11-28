package com.paytmbank.walletnew;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JdrFMi {
    public org.bouncycastle.openpgp.Gyx10a aXYSYCVY;
    public org.bouncycastle.openpgp.VVpVRy eszJ2B0a;
    public Boolean eLbhX59K = Boolean.FALSE;
    public Set zDWsfFRp = new HashSet();
    public String ivfTYNl = "googlepgp";

    public Object aXYSYCVY(org.bouncycastle.openpgp.O5Z56VT6 o5z56vt6) throws IOException {
        org.bouncycastle.openpgp.VVpVRy vVpVRy = new org.bouncycastle.openpgp.VVpVRy(o5z56vt6.zDWsfFRp(new Fs.HicDZW(this.aXYSYCVY)), new Fs.AAnYcst());
        this.eszJ2B0a = vVpVRy;
        Object objAXYSYCVY = vVpVRy.aXYSYCVY();
        if (!(objAXYSYCVY instanceof org.bouncycastle.openpgp.MY3jR)) {
            return objAXYSYCVY;
        }
        org.bouncycastle.openpgp.VVpVRy vVpVRy2 = new org.bouncycastle.openpgp.VVpVRy(((org.bouncycastle.openpgp.MY3jR) objAXYSYCVY).aXYSYCVY(), new Fs.AAnYcst());
        this.eszJ2B0a = vVpVRy2;
        return vVpVRy2.aXYSYCVY();
    }

    public org.bouncycastle.openpgp.N1vNRFSd dUI84(ByteArrayInputStream byteArrayInputStream) throws IOException {
        org.bouncycastle.openpgp.VVpVRy vVpVRy = new org.bouncycastle.openpgp.VVpVRy(org.bouncycastle.openpgp.ZKBAd.aXYSYCVY(byteArrayInputStream), new Fs.AAnYcst());
        this.eszJ2B0a = vVpVRy;
        Object objAXYSYCVY = vVpVRy.aXYSYCVY();
        return objAXYSYCVY instanceof org.bouncycastle.openpgp.N1vNRFSd ? (org.bouncycastle.openpgp.N1vNRFSd) objAXYSYCVY : (org.bouncycastle.openpgp.N1vNRFSd) this.eszJ2B0a.aXYSYCVY();
    }

    public org.bouncycastle.openpgp.U080F eLbhX59K(ByteArrayOutputStream byteArrayOutputStream, Object obj) throws org.bouncycastle.openpgp.XbU7b, IOException {
        org.bouncycastle.openpgp.VVpVRy vVpVRy = this.eszJ2B0a;
        if (vVpVRy == null) {
            throw new org.bouncycastle.openpgp.XbU7b("PGP Object Factory not initialized.");
        }
        if (!(obj instanceof org.bouncycastle.openpgp.U080F)) {
            throw new org.bouncycastle.openpgp.XbU7b("One-Pass Signature List not found on encrypted message.");
        }
        org.bouncycastle.openpgp.U080F u080f = (org.bouncycastle.openpgp.U080F) obj;
        Object objAXYSYCVY = vVpVRy.aXYSYCVY();
        byteArrayOutputStream.reset();
        if (!(objAXYSYCVY instanceof org.bouncycastle.openpgp.JQAVH)) {
            throw new org.bouncycastle.openpgp.XbU7b("Message is not a simple encrypted file - type unknown.");
        }
        InputStream inputStreamEszJ2B0a = ((org.bouncycastle.openpgp.JQAVH) objAXYSYCVY).eszJ2B0a();
        while (true) {
            int i10 = inputStreamEszJ2B0a.read();
            if (i10 < 0) {
                return u080f;
            }
            byteArrayOutputStream.write(i10);
        }
    }

    public Boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public org.bouncycastle.openpgp.O5Z56VT6 ivfTYNl(org.bouncycastle.openpgp.N1vNRFSd n1vNRFSd, org.bouncycastle.openpgp.LksRT6 lksRT6, Map map) throws org.bouncycastle.openpgp.XbU7b {
        Iterator itAXYSYCVY = n1vNRFSd.aXYSYCVY();
        this.aXYSYCVY = null;
        org.bouncycastle.openpgp.O5Z56VT6 o5z56vt6 = null;
        while (this.aXYSYCVY == null && itAXYSYCVY.hasNext()) {
            o5z56vt6 = (org.bouncycastle.openpgp.O5Z56VT6) itAXYSYCVY.next();
            org.bouncycastle.openpgp.Gyx10a gyx10aEszJ2B0a = I4xWns.eszJ2B0a(lksRT6.eLbhX59K(o5z56vt6.ivfTYNl()), map);
            this.aXYSYCVY = gyx10aEszJ2B0a;
            if (gyx10aEszJ2B0a != null && this.zDWsfFRp.contains(Long.valueOf(gyx10aEszJ2B0a.eszJ2B0a()))) {
                this.aXYSYCVY = null;
            }
        }
        if (o5z56vt6 == null) {
            throw new org.bouncycastle.openpgp.XbU7b("Invalid message found. No Encrypted Data List.");
        }
        org.bouncycastle.openpgp.Gyx10a gyx10a = this.aXYSYCVY;
        if (gyx10a == null) {
            throw new org.bouncycastle.openpgp.XbU7b("Secret key for message not found.");
        }
        this.zDWsfFRp.add(Long.valueOf(gyx10a.eszJ2B0a()));
        return o5z56vt6;
    }

    public void osx7Pl0E(ByteArrayInputStream byteArrayInputStream) throws IOException {
        p754yr.MY3jR mY3jR = new p754yr.MY3jR(byteArrayInputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i10 = mY3jR.read();
            if (i10 < 0) {
                this.eszJ2B0a = new org.bouncycastle.openpgp.VVpVRy(byteArrayOutputStream.toByteArray(), new Fs.AAnYcst());
                return;
            }
            byteArrayOutputStream.write(i10);
        }
    }

    public org.bouncycastle.openpgp.NUIvmoc zDWsfFRp(ByteArrayOutputStream byteArrayOutputStream, org.bouncycastle.openpgp.O5Z56VT6 o5z56vt6, org.bouncycastle.openpgp.U080F u080f) throws org.bouncycastle.openpgp.XbU7b {
        org.bouncycastle.openpgp.VVpVRy vVpVRy = this.eszJ2B0a;
        if (vVpVRy == null) {
            throw new org.bouncycastle.openpgp.XbU7b("PGP Object Factory not initialized.");
        }
        if (u080f == null) {
            throw new org.bouncycastle.openpgp.XbU7b("Signature list not found on encrypted message");
        }
        org.bouncycastle.openpgp.PGzD6265 pGzD6265 = (org.bouncycastle.openpgp.PGzD6265) vVpVRy.aXYSYCVY();
        if (pGzD6265.size() != u080f.size()) {
            throw new org.bouncycastle.openpgp.XbU7b("Unequal size of signature and one-pass signature list on encrypted message. ");
        }
        HashMap map = new HashMap();
        boolean z10 = false;
        for (int i10 = 0; i10 < pGzD6265.size(); i10++) {
            map.put(Long.valueOf(pGzD6265.aXYSYCVY(i10).ivfTYNl()), pGzD6265.aXYSYCVY(i10));
        }
        org.bouncycastle.openpgp.NUIvmoc nUIvmoc = null;
        int i11 = 0;
        while (!z10 && i11 < u080f.size()) {
            org.bouncycastle.openpgp.SFMiYa sFMiYaAXYSYCVY = u080f.aXYSYCVY(i11);
            org.bouncycastle.openpgp.NUIvmoc nUIvmocAXYSYCVY = I4xWns.aXYSYCVY(sFMiYaAXYSYCVY.ivfTYNl());
            if (nUIvmocAXYSYCVY != null) {
                sFMiYaAXYSYCVY.osx7Pl0E(new Fs.N1vNRFSd(), nUIvmocAXYSYCVY);
                sFMiYaAXYSYCVY.oZ7qYn(byteArrayOutputStream.toByteArray());
                if (sFMiYaAXYSYCVY.rjljd6i((org.bouncycastle.openpgp.RkdvoZ) map.get(Long.valueOf(sFMiYaAXYSYCVY.ivfTYNl())))) {
                    Iterator itZDWsfFRp = nUIvmocAXYSYCVY.zDWsfFRp();
                    while (itZDWsfFRp.hasNext()) {
                    }
                    z10 = true;
                }
            }
            i11++;
            nUIvmoc = nUIvmocAXYSYCVY;
        }
        if (!z10) {
            throw new org.bouncycastle.openpgp.XbU7b("Signature verification failed.");
        }
        if (o5z56vt6.eszJ2B0a() && !o5z56vt6.aXYSYCVY()) {
            throw new org.bouncycastle.openpgp.XbU7b("Data is integrity protected but integrity is lost.");
        }
        this.eLbhX59K = Boolean.TRUE;
        return nUIvmoc;
    }
}
