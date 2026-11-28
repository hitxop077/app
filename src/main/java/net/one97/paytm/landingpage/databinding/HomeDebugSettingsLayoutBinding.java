package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class HomeDebugSettingsLayoutBinding extends VI3TfJlk {
    public final LinearLayout accFlyoutFooter;
    protected Item mItem;
    public final TextView tvdebugSetting;

    public HomeDebugSettingsLayoutBinding(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i10);
        this.accFlyoutFooter = linearLayout;
        this.tvdebugSetting = textView;
    }

    public static HomeDebugSettingsLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static HomeDebugSettingsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Item getItem() {
        return this.mItem;
    }

    public abstract void setItem(Item item);

    @Deprecated
    public static HomeDebugSettingsLayoutBinding bind(View view, Object obj) {
        return (HomeDebugSettingsLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.home_debug_settings_layout);
    }

    @Deprecated
    public static HomeDebugSettingsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (HomeDebugSettingsLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_debug_settings_layout, viewGroup, z10, obj);
    }

    public static HomeDebugSettingsLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static HomeDebugSettingsLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeDebugSettingsLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.home_debug_settings_layout, null, false, obj);
    }
}
