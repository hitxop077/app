package p684wf;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static volatile AAnYcst aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: wf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C2318MY3jR implements AAnYcst {
        public static final C2318MY3jR eszJ2B0a = new C2318MY3jR();

        @Override // p684wf.AAnYcst
        public String aXYSYCVY(String key, String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            return str;
        }

        @Override // p684wf.AAnYcst
        public void dUI84(String message1, String message2, String flow, String screenName) {
            Intrinsics.checkNotNullParameter(message1, "message1");
            Intrinsics.checkNotNullParameter(message2, "message2");
            Intrinsics.checkNotNullParameter(flow, "flow");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
        }

        @Override // p684wf.AAnYcst
        public boolean eLbhX59K() {
            return AAnYcst.MY3jR.eszJ2B0a(this);
        }

        @Override // p684wf.AAnYcst
        public void eszJ2B0a(String str, String action, String screenName, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
        }

        @Override // p684wf.AAnYcst
        public Boolean ivfTYNl(String key, Boolean bool) {
            Intrinsics.checkNotNullParameter(key, "key");
            return bool;
        }

        @Override // p684wf.AAnYcst
        public String osx7Pl0E(String key, Object... args) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(args, "args");
            return key;
        }

        @Override // p684wf.AAnYcst
        public String zDWsfFRp(String str) {
            return AAnYcst.MY3jR.aXYSYCVY(this, str);
        }
    }

    public static /* synthetic */ String zDWsfFRp(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return mY3jR.eLbhX59K(str, str2);
    }

    public static /* synthetic */ void zPJpxWz(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = null;
        }
        if ((i10 & 64) != 0) {
            str7 = null;
        }
        if ((i10 & 128) != 0) {
            str8 = null;
        }
        if ((i10 & 256) != 0) {
            str9 = null;
        }
        mY3jR.rjljd6i(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public final Boolean aXYSYCVY(String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        return eszJ2B0a().ivfTYNl(key, bool);
    }

    public final boolean dUI84() {
        return eszJ2B0a().eLbhX59K();
    }

    public final String eLbhX59K(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return eszJ2B0a().aXYSYCVY(key, str);
    }

    public final AAnYcst eszJ2B0a() {
        AAnYcst aAnYcst = aXYSYCVY;
        return aAnYcst == null ? C2318MY3jR.eszJ2B0a : aAnYcst;
    }

    public final void ivfTYNl(AAnYcst provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (aXYSYCVY != null) {
            System.out.getClass();
        } else {
            aXYSYCVY = provider;
        }
    }

    public final String oZ7qYn(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return eszJ2B0a().zDWsfFRp(raw);
    }

    public final boolean osx7Pl0E() {
        return aXYSYCVY != null;
    }

    public final String q1ORKN(String key, Object... args) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(args, "args");
        return eszJ2B0a().osx7Pl0E(key, Arrays.copyOf(args, args.length));
    }

    public final void qLLw0g(String message1, String message2, String flow, String screenName) {
        Intrinsics.checkNotNullParameter(message1, "message1");
        Intrinsics.checkNotNullParameter(message2, "message2");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        eszJ2B0a().dUI84(message1, message2, flow, screenName);
    }

    public final void rjljd6i(String str, String action, String screenName, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        eszJ2B0a().eszJ2B0a(str, action, screenName, str2, str3, str4, str5, str6, str7);
    }
}
