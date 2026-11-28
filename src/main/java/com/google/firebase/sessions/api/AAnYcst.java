package com.google.firebase.sessions.api;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: com.google.firebase.sessions.api.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0894AAnYcst {
        public final String eszJ2B0a;

        public C0894AAnYcst(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.eszJ2B0a = sessionId;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0894AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C0894AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "SessionDetails(sessionId=" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        CRASHLYTICS,
        PERFORMANCE,
        MATT_SAYS_HI
    }

    MY3jR aXYSYCVY();

    void eLbhX59K(C0894AAnYcst c0894AAnYcst);

    boolean eszJ2B0a();
}
