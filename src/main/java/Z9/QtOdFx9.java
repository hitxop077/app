package Z9;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QtOdFx9 extends View.AccessibilityDelegate {
    public final /* synthetic */ Ic4QO aXYSYCVY;
    public final /* synthetic */ Ref.BooleanRef eLbhX59K;
    public final /* synthetic */ Ref.BooleanRef eszJ2B0a;
    public final /* synthetic */ AlertDialog zDWsfFRp;

    public QtOdFx9(Ref.BooleanRef booleanRef, Ic4QO ic4QO, Ref.BooleanRef booleanRef2, AlertDialog alertDialog) {
        this.eszJ2B0a = booleanRef;
        this.aXYSYCVY = ic4QO;
        this.eLbhX59K = booleanRef2;
        this.zDWsfFRp = alertDialog;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View host, int i10, Bundle bundle) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (i10 == 64) {
            this.eszJ2B0a.element = true;
            LogUtil logUtil = LogUtil.INSTANCE;
            this.aXYSYCVY.getClass();
            logUtil.getClass();
        }
        if (i10 == 16) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            this.aXYSYCVY.getClass();
            logUtil2.getClass();
            Ref.BooleanRef booleanRef = this.eszJ2B0a;
            if (!booleanRef.element && !this.eLbhX59K.element) {
                Ic4QO ic4QO = this.aXYSYCVY;
                AlertDialog alertDialog = this.zDWsfFRp;
                ic4QO.getClass();
                Ic4QO.rJCQt16(alertDialog);
                return true;
            }
            booleanRef.element = false;
        }
        if (i10 == 2097152) {
            Ref.BooleanRef booleanRef2 = this.eszJ2B0a;
            if (!booleanRef2.element && !this.eLbhX59K.element) {
                LogUtil logUtil3 = LogUtil.INSTANCE;
                this.aXYSYCVY.getClass();
                logUtil3.getClass();
                Ic4QO ic4QO2 = this.aXYSYCVY;
                AlertDialog alertDialog2 = this.zDWsfFRp;
                ic4QO2.getClass();
                Ic4QO.rJCQt16(alertDialog2);
                return true;
            }
            booleanRef2.element = false;
        }
        if (i10 == 32768) {
            Ref.BooleanRef booleanRef3 = this.eszJ2B0a;
            if (!booleanRef3.element && !this.eLbhX59K.element) {
                LogUtil logUtil4 = LogUtil.INSTANCE;
                this.aXYSYCVY.getClass();
                logUtil4.getClass();
                Ic4QO ic4QO3 = this.aXYSYCVY;
                AlertDialog alertDialog3 = this.zDWsfFRp;
                ic4QO3.getClass();
                Ic4QO.rJCQt16(alertDialog3);
                return true;
            }
            booleanRef3.element = false;
        }
        return super.performAccessibilityAction(host, i10, bundle);
    }
}
