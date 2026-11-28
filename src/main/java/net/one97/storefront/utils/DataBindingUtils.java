package net.one97.storefront.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBindingUtils {
    private DataBindingUtils() {
    }

    public static <T extends androidx.databinding.VI3TfJlk> T getViewBinding(ViewGroup viewGroup, int i10) {
        return (T) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), i10, viewGroup, false);
    }

    public static <T extends androidx.databinding.VI3TfJlk> T getViewBindingFromView(ViewGroup viewGroup, View view) {
        return (T) androidx.databinding.W7Cnq5.eszJ2B0a(view);
    }
}
