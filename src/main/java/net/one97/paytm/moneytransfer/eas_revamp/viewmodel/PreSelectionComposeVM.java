package net.one97.paytm.moneytransfer.eas_revamp.viewmodel;

import android.os.CountDownTimer;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.PreSelectionAlertUiModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)¨\u0006-"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/PreSelectionComposeVM;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "milliseconds", "", "i8UtiT", "(J)V", "vZ7b2", "", "n40GqHTQ", "()Z", "ueK9oLv", "required", "vY04b", "(Z)V", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;", "uiModel", "pRC4y", "(Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;)V", "onCleared", "", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Landroidx/lifecycle/AfGFIA;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "fragmentBankHealthRefreshTimer", "Landroidx/lifecycle/ZKBAd;", "gmzPK", "Landroidx/lifecycle/ZKBAd;", "mdZSo", "()Landroidx/lifecycle/ZKBAd;", "_fragmentBankHealthRefreshTimer", "Landroid/os/CountDownTimer;", "zYD7SXW6", "Landroid/os/CountDownTimer;", "bankHealthRefreshTimer", "xINpNt2d", "Z", "isTimerRunning", "fdmP9GD", "isRefreshTimerRequired", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreSelectionComposeVM extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isRefreshTimerRequired;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ZKBAd _fragmentBankHealthRefreshTimer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "PreSelectionComposeViewModel";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA fragmentBankHealthRefreshTimer;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isTimerRunning;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public CountDownTimer bankHealthRefreshTimer;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CountDownTimer {
        public final /* synthetic */ PreSelectionComposeVM eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, PreSelectionComposeVM preSelectionComposeVM) {
            super(j10, 1000L);
            this.eszJ2B0a = preSelectionComposeVM;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            String unused = this.eszJ2B0a.TAG;
            this.eszJ2B0a.isTimerRunning = false;
            this.eszJ2B0a.fragmentBankHealthRefreshTimer.setValue(null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            String unused = this.eszJ2B0a.TAG;
            this.eszJ2B0a.fragmentBankHealthRefreshTimer.setValue(String.valueOf(j10 / ((long) 1000)));
        }
    }

    public PreSelectionComposeVM() {
        AfGFIA afGFIA = new AfGFIA();
        this.fragmentBankHealthRefreshTimer = afGFIA;
        this._fragmentBankHealthRefreshTimer = afGFIA;
        this.isRefreshTimerRequired = true;
    }

    public final void i8UtiT(long milliseconds) {
        vY04b(false);
        this.isTimerRunning = true;
        this.bankHealthRefreshTimer = new MY3jR(milliseconds, this).start();
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final ZKBAd get_fragmentBankHealthRefreshTimer() {
        return this._fragmentBankHealthRefreshTimer;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final boolean getIsTimerRunning() {
        return this.isTimerRunning;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        vZ7b2();
    }

    public final void pRC4y(PreSelectionAlertUiModel uiModel) {
        List<AlertBottomSheetButton> btnCtas;
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"RECEIVER_BANK_HEALTH_RED", "SENDER_BANK_HEALTH_RED"}), uiModel != null ? uiModel.getType() : null) && uiModel != null && (btnCtas = uiModel.getBtnCtas()) != null) {
            List<AlertBottomSheetButton> list = btnCtas;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.equals(((AlertBottomSheetButton) it2.next()).getStyle(), "inline_bottomsheet", true)) {
                        if (getIsTimerRunning() || !getIsRefreshTimerRequired()) {
                            return;
                        }
                        uiModel.getType();
                        i8UtiT(UhFXwfhx.pOWyalWZ.q1ORKN().jjhZYMmG());
                        return;
                    }
                }
            }
        }
        vZ7b2();
    }

    /* JADX INFO: renamed from: ueK9oLv, reason: from getter */
    public final boolean getIsRefreshTimerRequired() {
        return this.isRefreshTimerRequired;
    }

    public final void vY04b(boolean required) {
        this.isRefreshTimerRequired = required;
    }

    public final void vZ7b2() {
        this.isTimerRunning = false;
        CountDownTimer countDownTimer = this.bankHealthRefreshTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.fragmentBankHealthRefreshTimer.setValue(null);
    }
}
