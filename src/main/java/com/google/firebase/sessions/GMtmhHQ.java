package com.google.firebase.sessions;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ {
    public static final AAnYcst osx7Pl0E = new AAnYcst(null);
    public final Function0 aXYSYCVY;
    public final String eLbhX59K;
    public final UjGBKKw eszJ2B0a;
    public RkdvoZ ivfTYNl;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GMtmhHQ eszJ2B0a() {
            Object objZPJpxWz = p183g.U080F.eszJ2B0a(p183g.RFQ3AA8.eszJ2B0a).zPJpxWz(GMtmhHQ.class);
            Intrinsics.checkNotNullExpressionValue(objZPJpxWz, "Firebase.app[SessionGenerator::class.java]");
            return (GMtmhHQ) objZPJpxWz;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    public GMtmhHQ(UjGBKKw timeProvider, Function0 uuidGenerator) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.eszJ2B0a = timeProvider;
        this.aXYSYCVY = uuidGenerator;
        this.eLbhX59K = aXYSYCVY();
        this.zDWsfFRp = -1;
    }

    public final String aXYSYCVY() {
        String string = ((UUID) this.aXYSYCVY.invoke()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "uuidGenerator().toString()");
        String lowerCase = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    public final RkdvoZ eLbhX59K() {
        RkdvoZ rkdvoZ = this.ivfTYNl;
        if (rkdvoZ != null) {
            return rkdvoZ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentSession");
        return null;
    }

    public final RkdvoZ eszJ2B0a() {
        int i10 = this.zDWsfFRp + 1;
        this.zDWsfFRp = i10;
        this.ivfTYNl = new RkdvoZ(i10 == 0 ? this.eLbhX59K : aXYSYCVY(), this.eLbhX59K, this.zDWsfFRp, this.eszJ2B0a.eszJ2B0a());
        return eLbhX59K();
    }

    public /* synthetic */ GMtmhHQ(UjGBKKw ujGBKKw, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(ujGBKKw, (i10 & 2) != 0 ? MY3jR.INSTANCE : function0);
    }
}
