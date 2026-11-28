package com.paytmbank.walletnew;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class D49PXsbM {
    public org.bouncycastle.openpgp.AAnYcst aXYSYCVY;
    public OutputStream dUI84;
    public List eLbhX59K;
    public org.bouncycastle.openpgp.LNd998w eszJ2B0a;
    public OutputStream ivfTYNl;
    public String oZ7qYn = "googlepgp";
    public OutputStream osx7Pl0E;
    public org.bouncycastle.openpgp.Lx1jI zDWsfFRp;

    public void aXYSYCVY(String str) throws Exception {
        List list = this.eLbhX59K;
        if (list == null || list.size() == 0) {
            throw new Exception("Signature Generator not initialized.");
        }
        if (this.dUI84 == null || this.osx7Pl0E == null) {
            throw new Exception("Output Stream of Data Generators not initialized.");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(wt.AXWzg4r.zPJpxWz(str));
        byte[] bArr = new byte[65536];
        while (true) {
            int i10 = byteArrayInputStream.read(bArr);
            if (i10 <= 0) {
                break;
            }
            this.dUI84.write(bArr, 0, i10);
            Iterator it2 = this.eLbhX59K.iterator();
            while (it2.hasNext()) {
                ((org.bouncycastle.openpgp.IMpOqqn) it2.next()).zPJpxWz(bArr, 0, i10);
            }
        }
        byteArrayInputStream.close();
        this.dUI84.close();
        this.zDWsfFRp.close();
        for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
            ((org.bouncycastle.openpgp.IMpOqqn) this.eLbhX59K.get(size)).eLbhX59K().aXYSYCVY(this.osx7Pl0E);
        }
    }

    public void eLbhX59K(org.bouncycastle.openpgp.NUIvmoc nUIvmoc, OutputStream outputStream) {
        Fs.XbU7b xbU7b = new Fs.XbU7b(2);
        xbU7b.osx7Pl0E(true);
        xbU7b.ivfTYNl(new SecureRandom());
        org.bouncycastle.openpgp.LNd998w lNd998w = new org.bouncycastle.openpgp.LNd998w(xbU7b);
        this.eszJ2B0a = lNd998w;
        lNd998w.aXYSYCVY(new Fs.JQAVH(nUIvmoc));
        this.ivfTYNl = this.eszJ2B0a.ivfTYNl(outputStream, new byte[65536]);
        org.bouncycastle.openpgp.AAnYcst aAnYcst = new org.bouncycastle.openpgp.AAnYcst(1);
        this.aXYSYCVY = aAnYcst;
        this.osx7Pl0E = aAnYcst.aXYSYCVY(this.ivfTYNl);
    }

    public void eszJ2B0a() throws IOException {
        this.aXYSYCVY.close();
        this.osx7Pl0E.close();
        this.eszJ2B0a.close();
        this.ivfTYNl.close();
    }

    public void ivfTYNl() throws Exception {
        if (this.osx7Pl0E == null) {
            throw new Exception("Compressed Output Stream not initialized.");
        }
        org.bouncycastle.openpgp.Lx1jI lx1jI = new org.bouncycastle.openpgp.Lx1jI();
        this.zDWsfFRp = lx1jI;
        this.dUI84 = lx1jI.eszJ2B0a(this.osx7Pl0E, 'b', "Encrypted Signed Messae", new Date(), new byte[65536]);
    }

    public void zDWsfFRp(org.bouncycastle.openpgp.LksRT6 lksRT6, Map map) throws Exception {
        org.bouncycastle.openpgp.Gyx10a gyx10aEszJ2B0a;
        this.eLbhX59K = new ArrayList();
        Iterator itAXYSYCVY = lksRT6.aXYSYCVY();
        boolean z10 = false;
        while (itAXYSYCVY.hasNext()) {
            Iterator itQ1ORKN = ((org.bouncycastle.openpgp.H8UuVVi) itAXYSYCVY.next()).q1ORKN();
            while (itQ1ORKN.hasNext()) {
                org.bouncycastle.openpgp.XR9Xco xR9Xco = (org.bouncycastle.openpgp.XR9Xco) itQ1ORKN.next();
                try {
                    gyx10aEszJ2B0a = I4xWns.eszJ2B0a(xR9Xco, map);
                } catch (Exception unused) {
                    gyx10aEszJ2B0a = null;
                }
                if (gyx10aEszJ2B0a != null) {
                    org.bouncycastle.openpgp.IMpOqqn iMpOqqn = new org.bouncycastle.openpgp.IMpOqqn(new Fs.LNd998w(xR9Xco.ivfTYNl().eszJ2B0a(), 2));
                    iMpOqqn.ivfTYNl(0, gyx10aEszJ2B0a);
                    Iterator itZDWsfFRp = xR9Xco.ivfTYNl().zDWsfFRp();
                    for (boolean z11 = true; itZDWsfFRp.hasNext() && z11; z11 = false) {
                        org.bouncycastle.openpgp.AliKj1I aliKj1I = new org.bouncycastle.openpgp.AliKj1I();
                        aliKj1I.aXYSYCVY(false, (String) itZDWsfFRp.next());
                        iMpOqqn.oZ7qYn(aliKj1I.eszJ2B0a());
                    }
                    this.eLbhX59K.add(iMpOqqn);
                    z10 = true;
                }
            }
        }
        if (!z10) {
            throw new Exception("No eligible private key found to add signature. ");
        }
        if (this.osx7Pl0E == null) {
            throw new Exception("Data Generators not initialized.");
        }
        int i10 = 0;
        while (i10 < this.eLbhX59K.size()) {
            ((org.bouncycastle.openpgp.IMpOqqn) this.eLbhX59K.get(i10)).zDWsfFRp(i10 != this.eLbhX59K.size() - 1).zDWsfFRp(this.osx7Pl0E);
            i10++;
        }
    }
}
