package p128e5;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(RFQ3AA8 eventRepository) {
        Intrinsics.checkNotNullParameter(eventRepository, "eventRepository");
        this.eszJ2B0a = eventRepository;
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.osx7Pl0E();
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a.getNetworkType();
    }

    public final void eszJ2B0a(p343l5.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eszJ2B0a.eLbhX59K(event);
    }

    public final boolean ivfTYNl(p343l5.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.eszJ2B0a.rjljd6i(event);
    }

    public final void zDWsfFRp() {
        this.eszJ2B0a.dUI84();
    }
}
