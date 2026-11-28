package com.paytm.utility.permission;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class JQAVH {
    public boolean onBlocked(Context context, ArrayList<String> arrayList) {
        return false;
    }

    public abstract void onGranted(Context context, ArrayList arrayList);

    public void onCancelled() {
    }

    public void onDialogDestroyed() {
    }

    public void onDialogDismissed() {
    }

    public void onGoToSettings() {
    }

    public void onAllowClicked(List<String> list) {
    }

    public void onDenied(Context context, ArrayList<String> arrayList) {
    }

    public void onReturnFromSettings(List<String> list, List<String> list2) {
    }

    public void onJustBlocked(Context context, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
    }
}
