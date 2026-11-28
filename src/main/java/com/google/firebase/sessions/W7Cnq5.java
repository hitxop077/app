package com.google.firebase.sessions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements GU39Hcg {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Q.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(Q.AAnYcst transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.eszJ2B0a = transportFactoryProvider;
    }

    public final byte[] eLbhX59K(IMpOqqn iMpOqqn) {
        String strAXYSYCVY = PGzD6265.eszJ2B0a.eLbhX59K().aXYSYCVY(iMpOqqn);
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        byte[] bytes = strAXYSYCVY.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.GU39Hcg
    public void eszJ2B0a(IMpOqqn sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ((qszy7qz.JQAVH) this.eszJ2B0a.get()).eszJ2B0a("FIREBASE_APPQUALITY_SESSION", IMpOqqn.class, qszy7qz.RFQ3AA8.aXYSYCVY("json"), new qszy7qz.GU39Hcg() { // from class: com.google.firebase.sessions.XbU7b
            @Override // qszy7qz.GU39Hcg
            public final Object apply(Object obj) {
                return this.eszJ2B0a.eLbhX59K((IMpOqqn) obj);
            }
        }).aXYSYCVY(qszy7qz.LNd998w.osx7Pl0E(sessionEvent));
    }
}
