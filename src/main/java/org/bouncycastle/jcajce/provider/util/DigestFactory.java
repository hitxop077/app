package org.bouncycastle.jcajce.provider.util;

import Tr.MY3jR;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;
import p273is.AAnYcst;
import p486pr.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class DigestFactory {
    private static Set md5 = new HashSet();
    private static Set sha1 = new HashSet();
    private static Set sha224 = new HashSet();
    private static Set sha256 = new HashSet();
    private static Set sha384 = new HashSet();
    private static Set sha512 = new HashSet();
    private static Set sha512_224 = new HashSet();
    private static Set sha512_256 = new HashSet();
    private static Set sha3_224 = new HashSet();
    private static Set sha3_256 = new HashSet();
    private static Set sha3_384 = new HashSet();
    private static Set sha3_512 = new HashSet();
    private static Set shake128 = new HashSet();
    private static Set shake256 = new HashSet();
    private static Map oids = new HashMap();

    static {
        md5.add("MD5");
        Set set = md5;
        JmXmcSi jmXmcSi = SFMiYa.ajI4U;
        set.add(jmXmcSi.d3penA());
        sha1.add("SHA1");
        sha1.add("SHA-1");
        Set set2 = sha1;
        JmXmcSi jmXmcSi2 = AAnYcst.rjljd6i;
        set2.add(jmXmcSi2.d3penA());
        sha224.add("SHA224");
        sha224.add("SHA-224");
        Set set3 = sha224;
        JmXmcSi jmXmcSi3 = p427nr.AAnYcst.osx7Pl0E;
        set3.add(jmXmcSi3.d3penA());
        sha256.add("SHA256");
        sha256.add("SHA-256");
        Set set4 = sha256;
        JmXmcSi jmXmcSi4 = p427nr.AAnYcst.eLbhX59K;
        set4.add(jmXmcSi4.d3penA());
        sha384.add("SHA384");
        sha384.add("SHA-384");
        Set set5 = sha384;
        JmXmcSi jmXmcSi5 = p427nr.AAnYcst.zDWsfFRp;
        set5.add(jmXmcSi5.d3penA());
        sha512.add("SHA512");
        sha512.add("SHA-512");
        Set set6 = sha512;
        JmXmcSi jmXmcSi6 = p427nr.AAnYcst.ivfTYNl;
        set6.add(jmXmcSi6.d3penA());
        sha512_224.add("SHA512(224)");
        sha512_224.add("SHA-512(224)");
        Set set7 = sha512_224;
        JmXmcSi jmXmcSi7 = p427nr.AAnYcst.dUI84;
        set7.add(jmXmcSi7.d3penA());
        sha512_256.add("SHA512(256)");
        sha512_256.add("SHA-512(256)");
        Set set8 = sha512_256;
        JmXmcSi jmXmcSi8 = p427nr.AAnYcst.oZ7qYn;
        set8.add(jmXmcSi8.d3penA());
        sha3_224.add("SHA3-224");
        Set set9 = sha3_224;
        JmXmcSi jmXmcSi9 = p427nr.AAnYcst.rjljd6i;
        set9.add(jmXmcSi9.d3penA());
        sha3_256.add("SHA3-256");
        Set set10 = sha3_256;
        JmXmcSi jmXmcSi10 = p427nr.AAnYcst.zPJpxWz;
        set10.add(jmXmcSi10.d3penA());
        sha3_384.add("SHA3-384");
        Set set11 = sha3_384;
        JmXmcSi jmXmcSi11 = p427nr.AAnYcst.qLLw0g;
        set11.add(jmXmcSi11.d3penA());
        sha3_512.add("SHA3-512");
        Set set12 = sha3_512;
        JmXmcSi jmXmcSi12 = p427nr.AAnYcst.q1ORKN;
        set12.add(jmXmcSi12.d3penA());
        shake128.add("SHAKE128");
        Set set13 = shake128;
        JmXmcSi jmXmcSi13 = p427nr.AAnYcst.uTIfLNK0;
        set13.add(jmXmcSi13.d3penA());
        shake256.add("SHAKE256");
        Set set14 = shake256;
        JmXmcSi jmXmcSi14 = p427nr.AAnYcst.uYRSwDm;
        set14.add(jmXmcSi14.d3penA());
        oids.put("MD5", jmXmcSi);
        oids.put(jmXmcSi.d3penA(), jmXmcSi);
        oids.put("SHA1", jmXmcSi2);
        oids.put("SHA-1", jmXmcSi2);
        oids.put(jmXmcSi2.d3penA(), jmXmcSi2);
        oids.put("SHA224", jmXmcSi3);
        oids.put("SHA-224", jmXmcSi3);
        oids.put(jmXmcSi3.d3penA(), jmXmcSi3);
        oids.put("SHA256", jmXmcSi4);
        oids.put("SHA-256", jmXmcSi4);
        oids.put(jmXmcSi4.d3penA(), jmXmcSi4);
        oids.put("SHA384", jmXmcSi5);
        oids.put("SHA-384", jmXmcSi5);
        oids.put(jmXmcSi5.d3penA(), jmXmcSi5);
        oids.put("SHA512", jmXmcSi6);
        oids.put("SHA-512", jmXmcSi6);
        oids.put(jmXmcSi6.d3penA(), jmXmcSi6);
        oids.put("SHA512(224)", jmXmcSi7);
        oids.put("SHA-512(224)", jmXmcSi7);
        oids.put(jmXmcSi7.d3penA(), jmXmcSi7);
        oids.put("SHA512(256)", jmXmcSi8);
        oids.put("SHA-512(256)", jmXmcSi8);
        oids.put(jmXmcSi8.d3penA(), jmXmcSi8);
        oids.put("SHA3-224", jmXmcSi9);
        oids.put(jmXmcSi9.d3penA(), jmXmcSi9);
        oids.put("SHA3-256", jmXmcSi10);
        oids.put(jmXmcSi10.d3penA(), jmXmcSi10);
        oids.put("SHA3-384", jmXmcSi11);
        oids.put(jmXmcSi11.d3penA(), jmXmcSi11);
        oids.put("SHA3-512", jmXmcSi12);
        oids.put(jmXmcSi12.d3penA(), jmXmcSi12);
        oids.put("SHAKE128", jmXmcSi13);
        oids.put(jmXmcSi13.d3penA(), jmXmcSi13);
        oids.put("SHAKE256", jmXmcSi14);
        oids.put(jmXmcSi14.d3penA(), jmXmcSi14);
    }

    public static LksRT6 getDigest(String str) {
        String strQ1ORKN = AXWzg4r.q1ORKN(str);
        if (sha1.contains(strQ1ORKN)) {
            return MY3jR.eLbhX59K();
        }
        if (md5.contains(strQ1ORKN)) {
            return MY3jR.eszJ2B0a();
        }
        if (sha224.contains(strQ1ORKN)) {
            return MY3jR.ivfTYNl();
        }
        if (sha256.contains(strQ1ORKN)) {
            return MY3jR.dUI84();
        }
        if (sha384.contains(strQ1ORKN)) {
            return MY3jR.rjljd6i();
        }
        if (sha512.contains(strQ1ORKN)) {
            return MY3jR.rtsRj();
        }
        if (sha512_224.contains(strQ1ORKN)) {
            return MY3jR.n84TFkA9();
        }
        if (sha512_256.contains(strQ1ORKN)) {
            return MY3jR.bsO5Vo();
        }
        if (sha3_224.contains(strQ1ORKN)) {
            return MY3jR.qLLw0g();
        }
        if (sha3_256.contains(strQ1ORKN)) {
            return MY3jR.uTIfLNK0();
        }
        if (sha3_384.contains(strQ1ORKN)) {
            return MY3jR.yxejkub();
        }
        if (sha3_512.contains(strQ1ORKN)) {
            return MY3jR.rJCQt16();
        }
        if (shake128.contains(strQ1ORKN)) {
            return MY3jR.sMxPLer();
        }
        if (shake256.contains(strQ1ORKN)) {
            return MY3jR.c1pvtY();
        }
        return null;
    }

    public static JmXmcSi getOID(String str) {
        return (JmXmcSi) oids.get(str);
    }

    public static boolean isSameDigest(String str, String str2) {
        if (sha1.contains(str) && sha1.contains(str2)) {
            return true;
        }
        if (sha224.contains(str) && sha224.contains(str2)) {
            return true;
        }
        if (sha256.contains(str) && sha256.contains(str2)) {
            return true;
        }
        if (sha384.contains(str) && sha384.contains(str2)) {
            return true;
        }
        if (sha512.contains(str) && sha512.contains(str2)) {
            return true;
        }
        if (sha512_224.contains(str) && sha512_224.contains(str2)) {
            return true;
        }
        if (sha512_256.contains(str) && sha512_256.contains(str2)) {
            return true;
        }
        if (sha3_224.contains(str) && sha3_224.contains(str2)) {
            return true;
        }
        if (sha3_256.contains(str) && sha3_256.contains(str2)) {
            return true;
        }
        if (sha3_384.contains(str) && sha3_384.contains(str2)) {
            return true;
        }
        if (sha3_512.contains(str) && sha3_512.contains(str2)) {
            return true;
        }
        return md5.contains(str) && md5.contains(str2);
    }
}
