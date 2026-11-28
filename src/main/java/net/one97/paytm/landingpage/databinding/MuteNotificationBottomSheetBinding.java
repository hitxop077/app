package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MuteNotificationBottomSheetBinding extends VI3TfJlk {
    public final ImageView bannerImage;
    public final AppCompatButton cancelButton;
    public final ImageView closeButton;
    public final TextView descriptionText;
    public final TextView muteInfoText;
    public final ConstraintLayout muteNotificationBottomSheet;
    public final RecyclerView muteOptionsRecyclerView;
    public final AppCompatButton proceedButton;
    public final TextView titleText;

    public MuteNotificationBottomSheetBinding(Object obj, View view, int i10, ImageView imageView, AppCompatButton appCompatButton, ImageView imageView2, TextView textView, TextView textView2, ConstraintLayout constraintLayout, RecyclerView recyclerView, AppCompatButton appCompatButton2, TextView textView3) {
        super(obj, view, i10);
        this.bannerImage = imageView;
        this.cancelButton = appCompatButton;
        this.closeButton = imageView2;
        this.descriptionText = textView;
        this.muteInfoText = textView2;
        this.muteNotificationBottomSheet = constraintLayout;
        this.muteOptionsRecyclerView = recyclerView;
        this.proceedButton = appCompatButton2;
        this.titleText = textView3;
    }

    public static MuteNotificationBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static MuteNotificationBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static MuteNotificationBottomSheetBinding bind(View view, Object obj) {
        return (MuteNotificationBottomSheetBinding) VI3TfJlk.bind(obj, view, GU39Hcg.mute_notification_bottom_sheet);
    }

    @Deprecated
    public static MuteNotificationBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (MuteNotificationBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.mute_notification_bottom_sheet, viewGroup, z10, obj);
    }

    public static MuteNotificationBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static MuteNotificationBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MuteNotificationBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.mute_notification_bottom_sheet, null, false, obj);
    }
}
