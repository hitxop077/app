package com.paytm.android.pd.base.activities;

import B3.MY3jR;
import android.content.res.Resources;
import androidx.activity.NUIvmoc;
import androidx.activity.UjGBKKw;
import androidx.activity.compose.AAnYcst;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.internal.RFQ3AA8;
import com.paytm.android.pd.base.activities.APDBaseComposeActivity;
import com.paytm.android.pd.base.viewmodel.VPDBaseComposeViewModel;
import com.paytm.android.pd.common.compose.ZKBAd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH%¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH$¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0004¢\u0006\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/paytm/android/pd/base/activities/APDBaseComposeActivity;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseComposeViewModel;", "VM", "LB3/MY3jR;", "STATE", "Lcom/paytm/android/pd/base/activities/APDBaseWithVMActivity;", "<init>", "()V", "", "fdmP9GD", "(Landroidx/compose/runtime/SFMiYa;I)V", "init", "vo5p9AUA", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class APDBaseComposeActivity<VM extends VPDBaseComposeViewModel<STATE>, STATE extends B3.MY3jR> extends APDBaseWithVMActivity<VM> {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {

        /* JADX INFO: renamed from: com.paytm.android.pd.base.activities.APDBaseComposeActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1079MY3jR implements Function2 {
            public final /* synthetic */ APDBaseComposeActivity njNibPNp;

            public C1079MY3jR(APDBaseComposeActivity aPDBaseComposeActivity) {
                this.njNibPNp = aPDBaseComposeActivity;
            }

            public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-500722263, i10, -1, "com.paytm.android.pd.base.activities.APDBaseComposeActivity.setContentView.<anonymous>.<anonymous> (APDBaseComposeActivity.kt:23)");
                }
                this.njNibPNp.fdmP9GD(sFMiYa, 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR() {
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1865293738, i10, -1, "com.paytm.android.pd.base.activities.APDBaseComposeActivity.setContentView.<anonymous> (APDBaseComposeActivity.kt:22)");
            }
            ZKBAd.aXYSYCVY(APDBaseComposeActivity.this.z4RQA(), RFQ3AA8.ivfTYNl(-500722263, true, new C1079MY3jR(APDBaseComposeActivity.this), sFMiYa, 54), sFMiYa, 48, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final boolean i2VlO(APDBaseComposeActivity aPDBaseComposeActivity, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDBaseComposeActivity.z4RQA();
    }

    public static final boolean xnFvJEz(APDBaseComposeActivity aPDBaseComposeActivity, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDBaseComposeActivity.z4RQA();
    }

    public abstract void fdmP9GD(SFMiYa sFMiYa, int i10);

    public abstract void init();

    @Override // com.paytm.android.pd.base.activities.APDBaseWithVMActivity
    public final void vo5p9AUA() {
        AAnYcst.aXYSYCVY(this, null, RFQ3AA8.eLbhX59K(-1865293738, true, new MY3jR()), 1, null);
        UjGBKKw.MY3jR mY3jR = UjGBKKw.ivfTYNl;
        NUIvmoc.aXYSYCVY(this, mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: A3.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDBaseComposeActivity.i2VlO(this.njNibPNp, (Resources) obj));
            }
        }), mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: A3.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDBaseComposeActivity.xnFvJEz(this.njNibPNp, (Resources) obj));
            }
        }));
        init();
    }
}
