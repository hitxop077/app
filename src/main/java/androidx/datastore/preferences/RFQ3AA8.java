package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.HicDZW;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements ReadOnlyProperty {
    public final o13po.AAnYcst aXYSYCVY;
    public final Function1 eLbhX59K;
    public final String eszJ2B0a;
    public final Object ivfTYNl;
    public volatile HicDZW osx7Pl0E;
    public final QLaNltKD zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Context $applicationContext;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, RFQ3AA8 rfq3aa8) {
            super(0);
            this.$applicationContext = context;
            this.this$0 = rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            Context applicationContext = this.$applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return AAnYcst.eszJ2B0a(applicationContext, this.this$0.eszJ2B0a);
        }
    }

    public RFQ3AA8(String name, o13po.AAnYcst aAnYcst, Function1 produceMigrations, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = name;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = produceMigrations;
        this.zDWsfFRp = scope;
        this.ivfTYNl = new Object();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public HicDZW getValue(Context thisRef, KProperty property) {
        HicDZW hicDZW;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        HicDZW hicDZW2 = this.osx7Pl0E;
        if (hicDZW2 != null) {
            return hicDZW2;
        }
        synchronized (this.ivfTYNl) {
            try {
                if (this.osx7Pl0E == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    androidx.datastore.preferences.core.N1vNRFSd n1vNRFSd = androidx.datastore.preferences.core.N1vNRFSd.eszJ2B0a;
                    o13po.AAnYcst aAnYcst = this.aXYSYCVY;
                    Function1 function1 = this.eLbhX59K;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.osx7Pl0E = n1vNRFSd.aXYSYCVY(aAnYcst, (List) function1.invoke(applicationContext), this.zDWsfFRp, new MY3jR(applicationContext, this));
                }
                hicDZW = this.osx7Pl0E;
                Intrinsics.checkNotNull(hicDZW);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hicDZW;
    }
}
