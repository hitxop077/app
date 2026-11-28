package org.jetbrains.compose.resources;

import android.content.Context;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.OhhnIqrf;
import androidx.test.platform.app.InstrumentationRegistry;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: org.jetbrains.compose.resources.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2151MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2151MY3jR(int i10) {
            super(2);
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MY3jR.eszJ2B0a(sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final Context aXYSYCVY() {
        return AndroidContextProvider.INSTANCE.eszJ2B0a();
    }

    public static final Context eLbhX59K() {
        return InstrumentationRegistry.eszJ2B0a().getContext();
    }

    public static final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1587247798);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1587247798, i10, -1, "org.jetbrains.compose.resources.PreviewContextConfigurationEffect (AndroidContextProvider.kt:35)");
            }
            if (((Boolean) sFMiYaMK94T.gA0EO(OhhnIqrf.eszJ2B0a())).booleanValue()) {
                AndroidContextProvider.INSTANCE.aXYSYCVY((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()));
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new C2151MY3jR(i10));
        }
    }
}
