package Bq;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 implements Aq.MY3jR {
    public final MY3jR eszJ2B0a;

    public RFQ3AA8(MY3jR persistance) {
        Intrinsics.checkNotNullParameter(persistance, "persistance");
        this.eszJ2B0a = persistance;
    }

    @Override // Aq.MY3jR
    public boolean aXYSYCVY(p782zq.AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.eszJ2B0a.zDWsfFRp(event) > 0;
    }

    @Override // Aq.MY3jR
    public void eLbhX59K(ArrayList collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.eszJ2B0a.eLbhX59K(collection);
    }

    @Override // Aq.MY3jR
    public ArrayList eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    @Override // Aq.MY3jR
    public int size() {
        return this.eszJ2B0a.aXYSYCVY();
    }
}
