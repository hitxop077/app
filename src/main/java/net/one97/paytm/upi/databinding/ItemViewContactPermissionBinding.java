package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemViewContactPermissionBinding extends androidx.databinding.VI3TfJlk {
    public final TextView allowContactsTextView;
    public final ConstraintLayout contactsPermissionLayout;
    public final View dottedLine;
    public final TextView heading;
    public final ImageView ivImage;
    protected Boolean mPermissionNeverAskAgain;
    public final TextView permissionSettings;
    public final TextView privacyPolicyTv;
    public final TextView tnc;

    public ItemViewContactPermissionBinding(Object obj, View view, int i10, TextView textView, ConstraintLayout constraintLayout, View view2, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.allowContactsTextView = textView;
        this.contactsPermissionLayout = constraintLayout;
        this.dottedLine = view2;
        this.heading = textView2;
        this.ivImage = imageView;
        this.permissionSettings = textView3;
        this.privacyPolicyTv = textView4;
        this.tnc = textView5;
    }

    public static ItemViewContactPermissionBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ItemViewContactPermissionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Boolean getPermissionNeverAskAgain() {
        return this.mPermissionNeverAskAgain;
    }

    public abstract void setPermissionNeverAskAgain(Boolean bool);

    @Deprecated
    public static ItemViewContactPermissionBinding bind(View view, Object obj) {
        return (ItemViewContactPermissionBinding) androidx.databinding.VI3TfJlk.bind(obj, view, net.one97.paytm.upi.SFMiYa.item_view_contact_permission);
    }

    @Deprecated
    public static ItemViewContactPermissionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ItemViewContactPermissionBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_contact_permission, viewGroup, z10, obj);
    }

    public static ItemViewContactPermissionBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ItemViewContactPermissionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemViewContactPermissionBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, net.one97.paytm.upi.SFMiYa.item_view_contact_permission, null, false, obj);
    }
}
