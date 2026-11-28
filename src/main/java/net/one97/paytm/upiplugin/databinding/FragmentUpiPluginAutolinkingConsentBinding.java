package net.one97.paytm.upiplugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import p363lp.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentUpiPluginAutolinkingConsentBinding extends VI3TfJlk {
    public final RoboTextView message;
    public final RoboTextView title;
    public final RoboTextView tvDone;

    public FragmentUpiPluginAutolinkingConsentBinding(Object obj, View view, int i10, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3) {
        super(obj, view, i10);
        this.message = roboTextView;
        this.title = roboTextView2;
        this.tvDone = roboTextView3;
    }

    public static FragmentUpiPluginAutolinkingConsentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentUpiPluginAutolinkingConsentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentUpiPluginAutolinkingConsentBinding bind(View view, Object obj) {
        return (FragmentUpiPluginAutolinkingConsentBinding) VI3TfJlk.bind(obj, view, XbU7b.fragment_upi_plugin_autolinking_consent);
    }

    @Deprecated
    public static FragmentUpiPluginAutolinkingConsentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentUpiPluginAutolinkingConsentBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.fragment_upi_plugin_autolinking_consent, viewGroup, z10, obj);
    }

    public static FragmentUpiPluginAutolinkingConsentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentUpiPluginAutolinkingConsentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentUpiPluginAutolinkingConsentBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.fragment_upi_plugin_autolinking_consent, null, false, obj);
    }
}
