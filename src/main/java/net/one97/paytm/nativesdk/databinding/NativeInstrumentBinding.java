package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class NativeInstrumentBinding extends VI3TfJlk {
    public final CoordinatorLayout clContentView;
    public final FrameLayout disableClickView;
    public final FrameLayout easypayBrowserFragment;
    public final FrameLayout fragmentContainer;

    public NativeInstrumentBinding(Object obj, View view, int i10, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        super(obj, view, i10);
        this.clContentView = coordinatorLayout;
        this.disableClickView = frameLayout;
        this.easypayBrowserFragment = frameLayout2;
        this.fragmentContainer = frameLayout3;
    }

    public static NativeInstrumentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static NativeInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static NativeInstrumentBinding bind(View view, Object obj) {
        return (NativeInstrumentBinding) VI3TfJlk.bind(obj, view, R.layout.native_instrument);
    }

    @Deprecated
    public static NativeInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (NativeInstrumentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instrument, viewGroup, z10, obj);
    }

    public static NativeInstrumentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static NativeInstrumentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (NativeInstrumentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.native_instrument, null, false, obj);
    }
}
