package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface ISfFragment {
    Fragment getSFFragment(ISfFragment iSfFragment);

    Object getWXSDKInstance();

    boolean isRendered();

    void onActivityResult(int i10, int i11, Intent intent);

    void setArguments(Bundle bundle);
}
