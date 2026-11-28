package Df;

import Ef.CommonPayResponseModel;
import Ef.LitePayResponseModel;
import com.android.volley.NetworkResponse;
import p483po.MandateResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface AAnYcst {
    void onError(NetworkResponse networkResponse);

    void onSuccess(CommonPayResponseModel commonPayResponseModel);

    void onSuccess(LitePayResponseModel litePayResponseModel);

    void onSuccess(MandateResponse mandateResponse);
}
