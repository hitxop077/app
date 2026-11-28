package com.paytm.sprint.sdk.sdui.actions;

import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "title", "message", "confirmText", "cancelText", "Lkotlin/Function0;", "", "onConfirm", "onDismiss", "PlatformAlertDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionExecutor_androidKt {
    public static final void PlatformAlertDialog(final String title, final String message, final String confirmText, final String str, final Function0<Unit> onConfirm, final Function0<Unit> onDismiss, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2124533301);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(title) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(confirmText) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onConfirm) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onDismiss) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2124533301, i11, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog (ActionExecutor.android.kt:500)");
            }
            sFMiYaMK94T.rJCQt16(-507537321);
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = str != null ? androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-853840608, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutor_androidKt.PlatformAlertDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i12) {
                    if ((i12 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-853840608, i12, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog.<anonymous> (ActionExecutor.android.kt:512)");
                    }
                    Function0<Unit> function0 = onDismiss;
                    final String str2 = str;
                    androidx.compose.material3.GU39Hcg.eLbhX59K(function0, null, false, null, null, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(159953091, true, new Function3<CPitRVD, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutor_androidKt.PlatformAlertDialog.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(CPitRVD cPitRVD, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(cPitRVD, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(CPitRVD TextButton, androidx.compose.runtime.SFMiYa sFMiYa4, int i13) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i13 & 17) == 16 && sFMiYa4.aXYSYCVY()) {
                                sFMiYa4.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(159953091, i13, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog.<anonymous>.<anonymous> (ActionExecutor.android.kt:513)");
                            }
                            IvVqPzQ.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa4, 0, 0, 131070);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa3, 54), sFMiYa3, 805306368, 510);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54) : null;
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.RFQ3AA8.eszJ2B0a(onDismiss, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1466524029, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutor_androidKt.PlatformAlertDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i12) {
                    if ((i12 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1466524029, i12, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog.<anonymous> (ActionExecutor.android.kt:506)");
                    }
                    Function0<Unit> function0 = onConfirm;
                    final String str2 = confirmText;
                    androidx.compose.material3.GU39Hcg.eLbhX59K(function0, null, false, null, null, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(332562918, true, new Function3<CPitRVD, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutor_androidKt.PlatformAlertDialog.2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(CPitRVD cPitRVD, androidx.compose.runtime.SFMiYa sFMiYa4, Integer num) {
                            invoke(cPitRVD, sFMiYa4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(CPitRVD TextButton, androidx.compose.runtime.SFMiYa sFMiYa4, int i13) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i13 & 17) == 16 && sFMiYa4.aXYSYCVY()) {
                                sFMiYa4.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(332562918, i13, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog.<anonymous>.<anonymous> (ActionExecutor.android.kt:507)");
                            }
                            IvVqPzQ.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa4, 0, 0, 131070);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa3, 54), sFMiYa3, 805306368, 510);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), null, mY3jRIvfTYNl, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-620773377, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutor_androidKt.PlatformAlertDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i12) {
                    if ((i12 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-620773377, i12, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog.<anonymous> (ActionExecutor.android.kt:503)");
                    }
                    IvVqPzQ.aXYSYCVY(title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa3, 0, 0, 131070);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1483077538, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.actions.ActionExecutor_androidKt.PlatformAlertDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i12) {
                    if ((i12 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1483077538, i12, -1, "com.paytm.sprint.sdk.sdui.actions.PlatformAlertDialog.<anonymous> (ActionExecutor.android.kt:504)");
                    }
                    IvVqPzQ.aXYSYCVY(message, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa3, 0, 0, 131070);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, sFMiYa2, ((i11 >> 15) & 14) | 1769520, 0, 16276);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.sdui.actions.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ActionExecutor_androidKt.PlatformAlertDialog$lambda$0(title, message, confirmText, str, onConfirm, onDismiss, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlatformAlertDialog$lambda$0(String str, String str2, String str3, String str4, Function0 function0, Function0 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        PlatformAlertDialog(str, str2, str3, str4, function0, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
