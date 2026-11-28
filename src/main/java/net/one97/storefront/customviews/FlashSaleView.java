package net.one97.storefront.customviews;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FlashSaleView extends AppCompatTextView {
    private static final String TAG = "FlashSaleView";
    private OnTimerStateChangedListener mListener;
    private CountDownTimer mTimer;
    private long remainingMillisec;

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnTimerStateChangedListener {
        void onEnded();

        void onUpdateRequired();
    }

    public FlashSaleView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshText() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        setText(String.format(Locale.ROOT, "%02d : %02d : %02d", Long.valueOf(timeUnit.toHours(this.remainingMillisec)), Long.valueOf(timeUnit.toMinutes(this.remainingMillisec) % 60), Long.valueOf(timeUnit.toSeconds(this.remainingMillisec) % 60)));
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LogUtils.d(TAG, "onAttachedToWindow: ");
        OnTimerStateChangedListener onTimerStateChangedListener = this.mListener;
        if (onTimerStateChangedListener != null) {
            onTimerStateChangedListener.onUpdateRequired();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtils.d(TAG, "onDetachedFromWindow: ");
        CountDownTimer countDownTimer = this.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mTimer = null;
        }
    }

    public void setRemainingTime(long j10) {
        if (j10 <= 0) {
            setText("");
            return;
        }
        this.remainingMillisec = j10;
        refreshText();
        CountDownTimer countDownTimer = this.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        ViewTimer viewTimer = new ViewTimer(j10);
        this.mTimer = viewTimer;
        viewTimer.start();
    }

    public void setStaticText(String str) {
        CountDownTimer countDownTimer = this.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        setText(str);
    }

    public void setTimerStateChangedListener(OnTimerStateChangedListener onTimerStateChangedListener) {
        this.mListener = onTimerStateChangedListener;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ViewTimer extends CountDownTimer {
        public ViewTimer(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LogUtils.d(FlashSaleView.TAG, "onFinish: ");
            FlashSaleView.this.setText(p497q7.SFMiYa.FILTER_TIME_MID);
            if (FlashSaleView.this.mListener != null) {
                FlashSaleView.this.mListener.onEnded();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            FlashSaleView.this.remainingMillisec = j10;
            LogUtils.d(FlashSaleView.TAG, "onTick: " + j10);
            FlashSaleView.this.refreshText();
        }

        public ViewTimer(long j10, long j11) {
            super(j10, j11);
        }
    }

    public FlashSaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FlashSaleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
