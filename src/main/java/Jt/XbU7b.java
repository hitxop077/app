package Jt;

import St.JmXmcSi;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b {
    public static final String ivfTYNl = "Jt.XbU7b";
    public final Hashtable aXYSYCVY;
    public String eLbhX59K;
    public Kt.MY3jR eszJ2B0a;
    public Rt.AAnYcst zDWsfFRp;

    public XbU7b(String str) {
        String str2 = ivfTYNl;
        Kt.MY3jR mY3jREszJ2B0a = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", str2);
        this.eszJ2B0a = mY3jREszJ2B0a;
        this.zDWsfFRp = null;
        mY3jREszJ2B0a.setResourceName(str);
        this.aXYSYCVY = new Hashtable();
        this.eLbhX59K = str;
        this.eszJ2B0a.fine(str2, "<Init>", "308");
    }

    public int aXYSYCVY() {
        int size;
        synchronized (this.aXYSYCVY) {
            size = this.aXYSYCVY.size();
        }
        return size;
    }

    public void dUI84() {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.fine(ivfTYNl, "open", "310");
            this.zDWsfFRp = null;
        }
    }

    public It.Bv3FS[] eLbhX59K() {
        It.Bv3FS[] bv3FSArr;
        synchronized (this.aXYSYCVY) {
            try {
                this.eszJ2B0a.fine(ivfTYNl, "getOutstandingDelTokens", "311");
                Vector vector = new Vector();
                Enumeration enumerationElements = this.aXYSYCVY.elements();
                while (enumerationElements.hasMoreElements()) {
                    It.Bv3FS bv3FS = (It.Bv3FS) enumerationElements.nextElement();
                    if (bv3FS != null && bv3FS.aXYSYCVY.q1ORKN() && !bv3FS.aXYSYCVY.uTIfLNK0()) {
                        vector.addElement(bv3FS);
                    }
                }
                bv3FSArr = (It.Bv3FS[]) vector.toArray(new It.Bv3FS[vector.size()]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bv3FSArr;
    }

    public void eszJ2B0a() {
        this.eszJ2B0a.fine(ivfTYNl, "clear", "305", new Object[]{Integer.valueOf(this.aXYSYCVY.size())});
        synchronized (this.aXYSYCVY) {
            this.aXYSYCVY.clear();
        }
    }

    public It.Bv3FS ivfTYNl(JmXmcSi jmXmcSi) {
        return (It.Bv3FS) this.aXYSYCVY.get(jmXmcSi.q1ORKN());
    }

    public void oZ7qYn(Rt.AAnYcst aAnYcst) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.fine(ivfTYNl, "quiesce", "309", new Object[]{aAnYcst});
            this.zDWsfFRp = aAnYcst;
        }
    }

    public It.Bv3FS osx7Pl0E(String str) {
        return (It.Bv3FS) this.aXYSYCVY.get(str);
    }

    public void q1ORKN(It.Bv3FS bv3FS, JmXmcSi jmXmcSi) {
        synchronized (this.aXYSYCVY) {
            try {
                Rt.AAnYcst aAnYcst = this.zDWsfFRp;
                if (aAnYcst != null) {
                    throw aAnYcst;
                }
                String strQ1ORKN = jmXmcSi.q1ORKN();
                this.eszJ2B0a.fine(ivfTYNl, "saveToken", "300", new Object[]{strQ1ORKN, jmXmcSi});
                uTIfLNK0(bv3FS, strQ1ORKN);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public It.Bv3FS qLLw0g(St.VI3TfJlk vI3TfJlk) {
        It.Bv3FS bv3FS;
        synchronized (this.aXYSYCVY) {
            try {
                String string = Integer.valueOf(vI3TfJlk.uTIfLNK0()).toString();
                if (this.aXYSYCVY.containsKey(string)) {
                    bv3FS = (It.Bv3FS) this.aXYSYCVY.get(string);
                    this.eszJ2B0a.fine(ivfTYNl, "restoreToken", "302", new Object[]{string, vI3TfJlk, bv3FS});
                } else {
                    bv3FS = new It.Bv3FS(this.eLbhX59K);
                    bv3FS.aXYSYCVY.rtsRj(true);
                    bv3FS.aXYSYCVY.n84TFkA9(string);
                    this.aXYSYCVY.put(string, bv3FS);
                    this.eszJ2B0a.fine(ivfTYNl, "restoreToken", "303", new Object[]{string, vI3TfJlk, bv3FS});
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bv3FS;
    }

    public It.Bv3FS rjljd6i(JmXmcSi jmXmcSi) {
        if (jmXmcSi != null) {
            return zPJpxWz(jmXmcSi.q1ORKN());
        }
        return null;
    }

    public String toString() {
        String string;
        String property = System.getProperty("line.separator", "\n");
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (this.aXYSYCVY) {
            try {
                Enumeration enumerationElements = this.aXYSYCVY.elements();
                while (enumerationElements.hasMoreElements()) {
                    stringBuffer.append("{" + ((It.Bv3FS) enumerationElements.nextElement()).aXYSYCVY + "}" + property);
                }
                string = stringBuffer.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return string;
    }

    public void uTIfLNK0(It.Bv3FS bv3FS, String str) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.fine(ivfTYNl, "saveToken", "307", new Object[]{str, bv3FS.toString()});
            bv3FS.aXYSYCVY.n84TFkA9(str);
            this.aXYSYCVY.put(str, bv3FS);
        }
    }

    public Vector zDWsfFRp() {
        Vector vector;
        synchronized (this.aXYSYCVY) {
            try {
                this.eszJ2B0a.fine(ivfTYNl, "getOutstandingTokens", "312");
                vector = new Vector();
                Enumeration enumerationElements = this.aXYSYCVY.elements();
                while (enumerationElements.hasMoreElements()) {
                    It.Bv3FS bv3FS = (It.Bv3FS) enumerationElements.nextElement();
                    if (bv3FS != null) {
                        vector.addElement(bv3FS);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vector;
    }

    public It.Bv3FS zPJpxWz(String str) {
        this.eszJ2B0a.fine(ivfTYNl, "removeToken", "306", new Object[]{str});
        if (str != null) {
            return (It.Bv3FS) this.aXYSYCVY.remove(str);
        }
        return null;
    }
}
