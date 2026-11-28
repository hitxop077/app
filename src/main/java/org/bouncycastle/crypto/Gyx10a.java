package org.bouncycastle.crypto;

import Tm.Ulw.WLAGPlVMjw;
import easypay.manager.Constants;
import java.math.BigInteger;
import java.security.Permission;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import kotlin.io.ConstantsKt;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Gyx10a {
    public static final AtomicReference q1ORKN;
    public static final boolean qLLw0g;
    public static final U080F rjljd6i;
    public static final AtomicReference zPJpxWz;
    public static final Logger eszJ2B0a = Logger.getLogger(Gyx10a.class.getName());
    public static final Permission aXYSYCVY = new VI3TfJlk(VI3TfJlk.GLOBAL_CONFIG);
    public static final Permission eLbhX59K = new VI3TfJlk(VI3TfJlk.THREAD_LOCAL_CONFIG);
    public static final Permission zDWsfFRp = new VI3TfJlk(VI3TfJlk.DEFAULT_RANDOM);
    public static final Permission ivfTYNl = new VI3TfJlk(VI3TfJlk.CONSTRAINTS);
    public static final ThreadLocal osx7Pl0E = new ThreadLocal();
    public static final Map dUI84 = Collections.synchronizedMap(new HashMap());
    public static final O0DWnU oZ7qYn = new RFQ3AA8(null);

    public static final class AAnYcst {
        public final Class aXYSYCVY;
        public final String eszJ2B0a;
        public static final AAnYcst eLbhX59K = new AAnYcst("ecImplicitlyCA", p725xr.GU39Hcg.class);
        public static final AAnYcst zDWsfFRp = new AAnYcst("dhDefaultParams", Or.JQAVH.class);
        public static final AAnYcst ivfTYNl = new AAnYcst(WLAGPlVMjw.BuT, Or.Gyx10a.class);

        public AAnYcst(String str, Class cls) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = cls;
        }
    }

    public static class RFQ3AA8 implements O0DWnU {
        public final ThreadLocal eszJ2B0a;

        public RFQ3AA8() {
            this.eszJ2B0a = new ThreadLocal();
        }

        @Override // org.bouncycastle.crypto.O0DWnU
        public SecureRandom get() {
            if (this.eszJ2B0a.get() == null) {
                this.eszJ2B0a.set(new SecureRandom());
            }
            return (SecureRandom) this.eszJ2B0a.get();
        }

        public /* synthetic */ RFQ3AA8(MY3jR mY3jR) {
            this();
        }
    }

    public static int aXYSYCVY(int i10) {
        if (i10 <= 1024) {
            return Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
        }
        if (i10 <= 2048) {
            return 224;
        }
        if (i10 <= 3072) {
            return 256;
        }
        if (i10 <= 7680) {
            return 384;
        }
        return ConstantsKt.MINIMUM_BLOCK_SIZE;
    }

    public static void dUI84(AAnYcst aAnYcst, Object... objArr) {
        if (!aAnYcst.aXYSYCVY.isAssignableFrom(objArr[0].getClass())) {
            throw new IllegalArgumentException("Bad property value passed");
        }
        oZ7qYn(aAnYcst, objArr);
        dUI84.put(aAnYcst.eszJ2B0a, objArr);
    }

    public static U080F eLbhX59K() {
        return rjljd6i;
    }

    public static void eszJ2B0a(VVpVRy vVpVRy) {
        ((U080F) q1ORKN.get()).eszJ2B0a(vVpVRy);
    }

    public static SecureRandom ivfTYNl(SecureRandom secureRandom) {
        return secureRandom == null ? zDWsfFRp() : secureRandom;
    }

    public static void oZ7qYn(AAnYcst aAnYcst, Object[] objArr) {
        ThreadLocal threadLocal = osx7Pl0E;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
        }
        map.put(aAnYcst.eszJ2B0a, objArr);
    }

    public static Object osx7Pl0E(AAnYcst aAnYcst, int i10) {
        Object[] objArrRjljd6i = rjljd6i(aAnYcst);
        if (objArrRjljd6i == null) {
            return null;
        }
        int i11 = 0;
        if (aAnYcst.aXYSYCVY.isAssignableFrom(Or.JQAVH.class)) {
            while (i11 != objArrRjljd6i.length) {
                Or.JQAVH jqavh = (Or.JQAVH) objArrRjljd6i[i11];
                if (jqavh.osx7Pl0E().bitLength() == i10) {
                    return jqavh;
                }
                i11++;
            }
        } else if (aAnYcst.aXYSYCVY.isAssignableFrom(Or.Gyx10a.class)) {
            while (i11 != objArrRjljd6i.length) {
                Or.Gyx10a gyx10a = (Or.Gyx10a) objArrRjljd6i[i11];
                if (gyx10a.aXYSYCVY().bitLength() == i10) {
                    return gyx10a;
                }
                i11++;
            }
        }
        return null;
    }

    public static Object[] rjljd6i(AAnYcst aAnYcst) {
        Map map = (Map) osx7Pl0E.get();
        if (map == null || !map.containsKey(aAnYcst.eszJ2B0a)) {
            map = dUI84;
        }
        return (Object[]) map.get(aAnYcst.eszJ2B0a);
    }

    public static SecureRandom zDWsfFRp() {
        AtomicReference atomicReference = zPJpxWz;
        androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference, null, oZ7qYn);
        return ((O0DWnU) atomicReference.get()).get();
    }

    public static Or.JQAVH zPJpxWz(Or.Gyx10a gyx10a) {
        return new Or.JQAVH(gyx10a.aXYSYCVY(), gyx10a.eszJ2B0a(), gyx10a.eLbhX59K(), aXYSYCVY(gyx10a.aXYSYCVY().bitLength()), 0, null, new Or.VVpVRy(gyx10a.zDWsfFRp().aXYSYCVY(), gyx10a.zDWsfFRp().eszJ2B0a()));
    }

    static {
        MY3jR mY3jR = new MY3jR();
        rjljd6i = mY3jR;
        zPJpxWz = new AtomicReference();
        AtomicReference atomicReference = new AtomicReference();
        q1ORKN = atomicReference;
        Or.Gyx10a gyx10a = new Or.Gyx10a(new BigInteger("fca682ce8e12caba26efccf7110e526db078b05edecbcd1eb4a208f3ae1617ae01f35b91a47e6df63413c5e12ed0899bcd132acd50d99151bdc43ee737592e17", 16), new BigInteger("962eddcc369cba8ebb260ee6b6a126d9346e38c5", 16), new BigInteger(lkIInf.DFPgOWQLTLI, 16), new Or.AXWzg4r(xt.XbU7b.aXYSYCVY("b869c82b35d70e1b1ff91b28e37a62ecdc34409b"), 123));
        Or.Gyx10a gyx10a2 = new Or.Gyx10a(new BigInteger("e9e642599d355f37c97ffd3567120b8e25c9cd43e927b3a9670fbec5d890141922d2c3b3ad2480093799869d1e846aab49fab0ad26d2ce6a22219d470bce7d777d4a21fbe9c270b57f607002f3cef8393694cf45ee3688c11a8c56ab127a3daf", 16), new BigInteger("9cdbd84c9f1ac2f38d0f80f42ab952e7338bf511", 16), new BigInteger("30470ad5a005fb14ce2d9dcd87e38bc7d1b1c5facbaecbe95f190aa7a31d23c4dbbcbe06174544401a5b2c020965d8c2bd2171d3668445771f74ba084d2029d83c1c158547f3a9f1a2715be23d51ae4d3e5a1f6a7064f316933a346d3f529252", 16), new Or.AXWzg4r(xt.XbU7b.aXYSYCVY("77d0f8c4dad15eb8c4f2f8d6726cefd96d5bb399"), 263));
        Or.Gyx10a gyx10a3 = new Or.Gyx10a(new BigInteger("fd7f53811d75122952df4a9c2eece4e7f611b7523cef4400c31e3f80b6512669455d402251fb593d8d58fabfc5f5ba30f6cb9b556cd7813b801d346ff26660b76b9950a5a49f9fe8047b1022c24fbba9d7feb7c61bf83b57e7c6a8a6150f04fb83f6d3c51ec3023554135a169132f675f3ae2b61d72aeff22203199dd14801c7", 16), new BigInteger("9760508f15230bccb292b982a2eb840bf0581cf5", 16), new BigInteger("f7e1a085d69b3ddecbbcab5c36b857b97994afbbfa3aea82f9574c0b3d0782675159578ebad4594fe67107108180b449167123e84c281613b7cf09328cc8a6e13c167a8b547c8d28e0a3ae1e2bb3a675916ea37f0bfa213562f1fb627a01243bcca4f1bea8519089a883dfe15ae59f06928b665e807b552564014c3bfecf492a", 16), new Or.AXWzg4r(xt.XbU7b.aXYSYCVY("8d5155894229d5e689ee01e6018a237e2cae64cd"), 92));
        Or.Gyx10a gyx10a4 = new Or.Gyx10a(new BigInteger("95475cf5d93e596c3fcd1d902add02f427f5f3c7210313bb45fb4d5bb2e5fe1cbd678cd4bbdd84c9836be1f31c0777725aeb6c2fc38b85f48076fa76bcd8146cc89a6fb2f706dd719898c2083dc8d896f84062e2c9c94d137b054a8d8096adb8d51952398eeca852a0af12df83e475aa65d4ec0c38a9560d5661186ff98b9fc9eb60eee8b030376b236bc73be3acdbd74fd61c1d2475fa3077b8f080467881ff7e1ca56fee066d79506ade51edbb5443a563927dbc4ba520086746175c8885925ebc64c6147906773496990cb714ec667304e261faee33b3cbdf008e0c3fa90650d97d3909c9275bf4ac86ffcb3d03e6dfc8ada5934242dd6d3bcca2a406cb0b", 16), new BigInteger("f8183668ba5fc5bb06b5981e6d8b795d30b8978d43ca0ec572e37e09939a9773", 16), new BigInteger("42debb9da5b3d88cc956e08787ec3f3a09bba5f48b889a74aaf53174aa0fbe7e3c5b8fcd7a53bef563b0e98560328960a9517f4014d3325fc7962bf1e049370d76d1314a76137e792f3f0db859d095e4a5b932024f079ecf2ef09c797452b0770e1350782ed57ddf794979dcef23cb96f183061965c4ebc93c9c71c56b925955a75f94cccf1449ac43d586d0beee43251b0b2287349d68de0d144403f13e802f4146d882e057af19b6f6275c6676c8fa0e3ca2713a3257fd1b27d0639f695e347d8d1cf9ac819a26ca9b04cb0eb9b7b035988d15bbac65212a55239cfc7e58fae38d7250ab9991ffbc97134025fe8ce04c4399ad96569be91a546f4978693c7a", 16), new Or.AXWzg4r(xt.XbU7b.aXYSYCVY("b0b4417601b59cbc9d8ac8f935cadaec4f5fbb2f23785609ae466748d9b5a536"), 497));
        dUI84(AAnYcst.ivfTYNl, gyx10a, gyx10a2, gyx10a3, gyx10a4);
        dUI84(AAnYcst.zDWsfFRp, zPJpxWz(gyx10a), zPJpxWz(gyx10a2), zPJpxWz(gyx10a3), zPJpxWz(gyx10a4));
        atomicReference.set(eLbhX59K());
        qLLw0g = atomicReference.get() != mY3jR;
    }

    public static class MY3jR implements U080F {
        @Override // org.bouncycastle.crypto.U080F
        public void eszJ2B0a(VVpVRy vVpVRy) {
        }
    }
}
