package com.paytm.android.chat.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.W7Cnq5;
import com.paytm.android.chat.AXWzg4r;
import com.paytm.android.chat.IMpOqqn;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.utils.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AudioPlayView extends ConstraintLayout {
    public SeekBar gmzPK;
    public TextView njNibPNp;
    public ImageView vo5p9AUA;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    public AudioPlayView(Context context) {
        super(context);
    }

    public SeekBar getAudioBar() {
        return this.gmzPK;
    }

    public ImageView getImagePlay() {
        return this.vo5p9AUA;
    }

    public void setAudioTime(int i10, int i11) {
        if (i10 > 0) {
            SeekBar seekBar = this.gmzPK;
            if (seekBar != null) {
                seekBar.setMax(i11);
                this.gmzPK.setProgress(i10);
            }
            TextView textView = this.njNibPNp;
            if (textView != null) {
                textView.setText(NUIvmoc.yxejkub(i10));
                return;
            }
            return;
        }
        this.vo5p9AUA.setImageResource(AXWzg4r.chat_icon_group_chat_audio_stop);
        SeekBar seekBar2 = this.gmzPK;
        if (seekBar2 != null) {
            seekBar2.setMax(i11);
            this.gmzPK.setProgress(i10);
        }
        TextView textView2 = this.njNibPNp;
        if (textView2 != null) {
            textView2.setText(NUIvmoc.yxejkub(i10));
        }
    }

    public void setImagePlay(boolean z10) {
        this.xINpNt2d = z10;
        if (z10) {
            this.vo5p9AUA.setImageResource(AXWzg4r.chat_icon_group_chat_audio_play);
            return;
        }
        if (this.gmzPK.getProgress() == this.gmzPK.getMax()) {
            this.gmzPK.setProgress(0);
            this.njNibPNp.setText(NUIvmoc.yxejkub(0L));
        }
        this.vo5p9AUA.setImageResource(AXWzg4r.chat_icon_group_chat_audio_stop);
    }

    public boolean zPJpxWz() {
        return this.xINpNt2d;
    }

    public AudioPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, IMpOqqn.AudioPlayView);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.AudioPlayView_isSelf, true);
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getColor(IMpOqqn.AudioPlayView_icon_tint, 0);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = z10 ? View.inflate(getContext(), Jg4Z0Io9.chat_view_audio_play, this) : View.inflate(getContext(), Jg4Z0Io9.chat_view_audio_play_other, this);
        this.vo5p9AUA = (ImageView) viewInflate.findViewById(JmXmcSi.image_group_chat_play_bt);
        this.njNibPNp = (TextView) viewInflate.findViewById(JmXmcSi.text_group_chat_audio_time);
        this.gmzPK = (SeekBar) viewInflate.findViewById(JmXmcSi.seekbar_group_chat_audio_time);
        int i10 = this.zYD7SXW6;
        if (i10 != 0) {
            W7Cnq5.eLbhX59K(this.vo5p9AUA, ColorStateList.valueOf(i10));
            this.njNibPNp.setTextColor(this.zYD7SXW6);
            this.gmzPK.getThumb().setColorFilter(this.zYD7SXW6, PorterDuff.Mode.SRC_ATOP);
        }
    }
}
