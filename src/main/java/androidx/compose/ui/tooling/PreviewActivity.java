package androidx.compose.ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.material.CWlPQz9u;
import androidx.compose.material.FtRxP0tp;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "composableFqn", "p9kPGd", "(Ljava/lang/String;)V", "className", "methodName", "parameterProvider", "mVyDwN", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "ui-tooling_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PreviewActivity extends ComponentActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "PreviewActivity";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ String $className;
        final /* synthetic */ String $methodName;
        final /* synthetic */ Object[] $previewParameters;

        /* JADX INFO: renamed from: androidx.compose.ui.tooling.PreviewActivity$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0551AAnYcst extends Lambda implements Function3 {
            final /* synthetic */ String $className;
            final /* synthetic */ AjKBk $index;
            final /* synthetic */ String $methodName;
            final /* synthetic */ Object[] $previewParameters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0551AAnYcst(String str, String str2, Object[] objArr, AjKBk ajKBk) {
                super(3);
                this.$className = str;
                this.$methodName = str2;
                this.$previewParameters = objArr;
                this.$index = ajKBk;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
                invoke((Q5YIo) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Q5YIo q5YIo, androidx.compose.runtime.SFMiYa sFMiYa, int i10) throws Exception {
                if ((i10 & 6) == 0) {
                    i10 |= sFMiYa.mTWLV(q5YIo) ? 4 : 2;
                }
                if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(57310875, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:113)");
                }
                androidx.compose.ui.JQAVH jqavhRjljd6i = Db8eU7XV.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, q5YIo);
                String str = this.$className;
                String str2 = this.$methodName;
                Object[] objArr = this.$previewParameters;
                AjKBk ajKBk = this.$index;
                UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhRjljd6i);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.tooling.MY3jR.eszJ2B0a.dUI84(str, str2, sFMiYa, objArr[ajKBk.zDWsfFRp()]);
                sFMiYa.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ AjKBk $index;
            final /* synthetic */ Object[] $previewParameters;

            /* JADX INFO: renamed from: androidx.compose.ui.tooling.PreviewActivity$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0552MY3jR extends Lambda implements Function0 {
                final /* synthetic */ AjKBk $index;
                final /* synthetic */ Object[] $previewParameters;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0552MY3jR(AjKBk ajKBk, Object[] objArr) {
                    super(0);
                    this.$index = ajKBk;
                    this.$previewParameters = objArr;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m265invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m265invoke() {
                    AjKBk ajKBk = this.$index;
                    ajKBk.dUI84((ajKBk.zDWsfFRp() + 1) % this.$previewParameters.length);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object[] objArr, AjKBk ajKBk) {
                super(2);
                this.$previewParameters = objArr;
                this.$index = ajKBk;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(958604965, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:123)");
                }
                Function2 function2EszJ2B0a = androidx.compose.ui.tooling.RFQ3AA8.eszJ2B0a.eszJ2B0a();
                boolean zANB31q = sFMiYa.aNB31q(this.$previewParameters);
                AjKBk ajKBk = this.$index;
                Object[] objArr = this.$previewParameters;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new C0552MY3jR(ajKBk, objArr);
                    sFMiYa.z3luKc(objSgXstV);
                }
                CWlPQz9u.eszJ2B0a(function2EszJ2B0a, (Function0) objSgXstV, null, null, null, null, 0L, 0L, null, sFMiYa, 6, 508);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object[] objArr, String str, String str2) {
            super(2);
            this.$previewParameters = objArr;
            this.$className = str;
            this.$methodName = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-861939235, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:109)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = ANdw3bYe.eszJ2B0a(0);
                sFMiYa.z3luKc(objSgXstV);
            }
            AjKBk ajKBk = (AjKBk) objSgXstV;
            FtRxP0tp.eszJ2B0a(null, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(958604965, true, new MY3jR(this.$previewParameters, ajKBk), sFMiYa, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(57310875, true, new C0551AAnYcst(this.$className, this.$methodName, this.$previewParameters, ajKBk), sFMiYa, 54), sFMiYa, 196608, 12582912, 131039);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ String $className;
        final /* synthetic */ String $methodName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2) {
            super(2);
            this.$className = str;
            this.$methodName = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Exception {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) throws Exception {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-840626948, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setComposableContent.<anonymous> (PreviewActivity.android.kt:76)");
            }
            androidx.compose.ui.tooling.MY3jR.eszJ2B0a.dUI84(this.$className, this.$methodName, sFMiYa, new Object[0]);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ String $className;
        final /* synthetic */ String $methodName;
        final /* synthetic */ Object[] $previewParameters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, String str2, Object[] objArr) {
            super(2);
            this.$className = str;
            this.$methodName = str2;
            this.$previewParameters = objArr;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Exception {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) throws Exception {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1901447514, i10, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:134)");
            }
            androidx.compose.ui.tooling.MY3jR mY3jR = androidx.compose.ui.tooling.MY3jR.eszJ2B0a;
            String str = this.$className;
            String str2 = this.$methodName;
            Object[] objArr = this.$previewParameters;
            mY3jR.dUI84(str, str2, sFMiYa, Arrays.copyOf(objArr, objArr.length));
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    public final void mVyDwN(String className, String methodName, String parameterProvider) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object[] objArrOsx7Pl0E = JQAVH.osx7Pl0E(JQAVH.eszJ2B0a(parameterProvider), getIntent().getIntExtra("parameterProviderIndex", -1));
        if (objArrOsx7Pl0E.length > 1) {
            androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-861939235, true, new AAnYcst(objArrOsx7Pl0E, className, methodName)), 1, null);
        } else {
            androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1901447514, true, new RFQ3AA8(className, methodName, objArrOsx7Pl0E)), 1, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String stringExtra;
        super.onCreate(savedInstanceState);
        if ((getApplicationInfo().flags & 2) == 0) {
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        p9kPGd(stringExtra);
    }

    public final void p9kPGd(String composableFqn) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(composableFqn, '.', (String) null, 2, (Object) null);
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(composableFqn, '.', (String) null, 2, (Object) null);
        String stringExtra = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra != null) {
            mVyDwN(strSubstringBeforeLast$default, strSubstringAfterLast$default, stringExtra);
        } else {
            androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-840626948, true, new MY3jR(strSubstringBeforeLast$default, strSubstringAfterLast$default)), 1, null);
        }
    }
}
