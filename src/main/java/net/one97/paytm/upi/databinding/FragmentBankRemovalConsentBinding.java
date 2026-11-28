package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBankRemovalConsentBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView close;
    public final RoboTextView linkOther;
    public final RoboTextView message;
    public final RoboTextView title;
    public final RoboTextView yesRemove;

    public FragmentBankRemovalConsentBinding(Object obj, View view, int i10, ImageView imageView, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4) {
        super(obj, view, i10);
        this.close = imageView;
        this.linkOther = roboTextView;
        this.message = roboTextView2;
        this.title = roboTextView3;
        this.yesRemove = roboTextView4;
    }

    public static FragmentBankRemovalConsentBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentBankRemovalConsentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static FragmentBankRemovalConsentBinding bind(View view, Object obj) {
        return (FragmentBankRemovalConsentBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.fragment_bank_removal_consent);
    }

    @Deprecated
    public static FragmentBankRemovalConsentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentBankRemovalConsentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_bank_removal_consent, viewGroup, z10, obj);
    }

    public static FragmentBankRemovalConsentBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentBankRemovalConsentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBankRemovalConsentBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.fragment_bank_removal_consent, null, false, obj);
    }
}
