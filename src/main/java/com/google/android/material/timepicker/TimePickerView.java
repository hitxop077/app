package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import g13xi.HicDZW;
import g13xi.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class TimePickerView extends ConstraintLayout {
    public final View.OnClickListener fdmP9GD;
    public final ClockHandView gmzPK;
    public final Chip njNibPNp;
    public final Chip vo5p9AUA;
    public final MaterialButtonToggleGroup xINpNt2d;
    public final ClockFaceView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends GestureDetector.SimpleOnGestureListener {
        public AAnYcst() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.q1ORKN(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.qLLw0g(TimePickerView.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnTouchListener {
        public final /* synthetic */ GestureDetector njNibPNp;

        public RFQ3AA8(GestureDetector gestureDetector) {
            this.njNibPNp = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.njNibPNp.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ LNd998w q1ORKN(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    public static /* synthetic */ N1vNRFSd qLLw0g(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.vo5p9AUA.sendAccessibilityEvent(8);
        }
    }

    public final void uTIfLNK0() {
        Chip chip = this.njNibPNp;
        int i10 = W7Cnq5.selection_type;
        chip.setTag(i10, 12);
        this.vo5p9AUA.setTag(i10, 10);
        this.njNibPNp.setOnClickListener(this.fdmP9GD);
        this.vo5p9AUA.setOnClickListener(this.fdmP9GD);
        this.njNibPNp.setAccessibilityClassName("android.view.View");
        this.vo5p9AUA.setAccessibilityClassName("android.view.View");
    }

    public final void uYRSwDm() {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(new GestureDetector(getContext(), new AAnYcst()));
        this.njNibPNp.setOnTouchListener(rfq3aa8);
        this.vo5p9AUA.setOnTouchListener(rfq3aa8);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.fdmP9GD = new MY3jR();
        LayoutInflater.from(context).inflate(HicDZW.material_timepicker, this);
        this.zYD7SXW6 = (ClockFaceView) findViewById(W7Cnq5.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(W7Cnq5.material_clock_period_toggle);
        this.xINpNt2d = materialButtonToggleGroup;
        materialButtonToggleGroup.aXYSYCVY(new MaterialButtonToggleGroup.LNd998w() { // from class: com.google.android.material.timepicker.LNd998w
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.LNd998w
            public final void eszJ2B0a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                this.eszJ2B0a.getClass();
            }
        });
        this.njNibPNp = (Chip) findViewById(W7Cnq5.material_minute_tv);
        this.vo5p9AUA = (Chip) findViewById(W7Cnq5.material_hour_tv);
        this.gmzPK = (ClockHandView) findViewById(W7Cnq5.material_clock_hand);
        uYRSwDm();
        uTIfLNK0();
    }
}
