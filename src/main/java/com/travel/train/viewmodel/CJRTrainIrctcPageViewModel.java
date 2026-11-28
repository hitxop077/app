package com.travel.train.viewmodel;

import H9.MY3jR;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.google.gson.Gson;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.travel.train.model.CJRIRCTCUserStatus;
import com.travel.train.model.CJRNewErrorFormat;
import com.travel.train.model.CJRTrainForgotPassword;
import com.travel.train.model.CJRTrainMsgResponse;
import com.travel.train.model.CJRTrainNetworkErrorModel;
import com.travel.train.model.CJRTrainOrderStatus;
import com.travel.train.model.CJRTrainRecentBooking;
import com.travel.train.model.irctc.request.CJRTrainIrctcBackOptionsApiRequest;
import com.travel.train.model.irctc.request.CJRTrainIrctcChangeUserIdApiRequest;
import com.travel.train.model.irctc.response.CJRTrainIrctcBackOptionsApiResponse;
import com.travel.train.viewmodel.CJRTrainIrctcPageViewModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JE\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\n2\u0006\u0010\r\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u0019\u001a\u00020\u000e2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u000e2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\n¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J+\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010!2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\b\u0012\u0004\u0012\u0002000,¢\u0006\u0004\b1\u0010/J\u0013\u00103\u001a\b\u0012\u0004\u0012\u0002020,¢\u0006\u0004\b3\u0010/J\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040,¢\u0006\u0004\b5\u0010/J\u0013\u00107\u001a\b\u0012\u0004\u0012\u0002060,¢\u0006\u0004\b7\u0010/J\u0013\u00109\u001a\b\u0012\u0004\u0012\u0002080,¢\u0006\u0004\b9\u0010/J\u0013\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00170,¢\u0006\u0004\b:\u0010/J\u0013\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00170,¢\u0006\u0004\b;\u0010/J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0,¢\u0006\u0004\b=\u0010/R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010AR!\u0010H\u001a\b\u0012\u0004\u0012\u00020-0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR!\u0010K\u001a\b\u0012\u0004\u0012\u0002000C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR!\u0010N\u001a\b\u0012\u0004\u0012\u0002020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010E\u001a\u0004\bM\u0010GR!\u0010Q\u001a\b\u0012\u0004\u0012\u0002040C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bP\u0010GR!\u0010T\u001a\b\u0012\u0004\u0012\u0002060C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bS\u0010GR!\u0010W\u001a\b\u0012\u0004\u0012\u0002080C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010E\u001a\u0004\bV\u0010GR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00170C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010E\u001a\u0004\bY\u0010GR!\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00170C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010E\u001a\u0004\b\\\u0010GR!\u0010`\u001a\b\u0012\u0004\u0012\u00020<0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010E\u001a\u0004\b_\u0010G¨\u0006a"}, d2 = {"Lcom/travel/train/viewmodel/CJRTrainIrctcPageViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "LH9/MY3jR;", "mCJRTrainRepository", "<init>", "(LH9/MY3jR;)V", "", "apiUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "headers", "Lcom/travel/train/model/irctc/request/CJRTrainIrctcBackOptionsApiRequest;", "requestBody", "", "p5ixf7A", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/travel/train/model/irctc/request/CJRTrainIrctcBackOptionsApiRequest;)V", "Lcom/travel/train/model/irctc/request/CJRTrainIrctcChangeUserIdApiRequest;", "vZ7b2", "(Ljava/lang/String;Ljava/util/HashMap;Lcom/travel/train/model/irctc/request/CJRTrainIrctcChangeUserIdApiRequest;)V", "irctcUserId", "pYrsb", "(Ljava/lang/String;)V", "", "isReseller", "t6NhO2", "(Ljava/util/HashMap;Z)V", "bbHLTg0", "(Ljava/util/HashMap;)V", "emailOrMobile", "isEmail", "hk3cm", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "", "statusCode", "model", "Lcom/paytm/network/model/NetworkCustomError;", "networkCustomError", "handleErrorCode", "(ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;)V", "Landroidx/lifecycle/ZKBAd;", "Lcom/travel/train/model/CJRIRCTCUserStatus;", "xaBTL6e", "()Landroidx/lifecycle/ZKBAd;", "Lcom/travel/train/model/irctc/response/CJRTrainIrctcBackOptionsApiResponse;", "zY0gbzI", "Lcom/travel/train/model/CJRTrainOrderStatus;", "fxjjp3L", "Lcom/travel/train/model/CJRTrainMsgResponse;", "m8rcW6", "Lcom/travel/train/model/CJRTrainRecentBooking;", "lJEvO", "Lcom/travel/train/model/CJRTrainForgotPassword;", "znIff", "cS1hSU", "hOufK", "Lcom/travel/train/model/CJRTrainNetworkErrorModel;", "mO2eijT", "njNibPNp", "LH9/MY3jR;", "vo5p9AUA", "Ljava/lang/String;", "LOG_TAG", "Landroidx/lifecycle/AfGFIA;", "gmzPK", "Lkotlin/Lazy;", "vtWRdB6", "()Landroidx/lifecycle/AfGFIA;", "mIrctcUserStatusApiResponseLiveData", "zYD7SXW6", "lLajV96G", "mIrctcBackOptionsApiResponseLivedata", "xINpNt2d", "lRish", "mIrctcChangeUserIdApiResponseLiveData", "fdmP9GD", "rGuJugJ", "mTrainHomeMessageApiResponseLiveData", "vskcqLTQ", "aaT6EaG", "mTrainRecentBookingApiResponseLiveData", "pz7TsV", "lAA5v0F", "mForgotPasswordApiResponseLiveData", "dNE3s", "rOicYIrx", "mShowIrctcBackOptionsProgressBarLivedata", "i2VlO", "dQccS3", "mShowProgressBar", "zigsCJW", "kHUok5hr", "handleApiErrorLiveData", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRTrainIrctcPageViewModel extends Q5YIo implements PaytmCommonApiListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy mShowIrctcBackOptionsProgressBarLivedata;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy mTrainHomeMessageApiResponseLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy mIrctcUserStatusApiResponseLiveData;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy mShowProgressBar;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR mCJRTrainRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy mForgotPasswordApiResponseLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String LOG_TAG;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy mTrainRecentBookingApiResponseLiveData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy mIrctcChangeUserIdApiResponseLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy mIrctcBackOptionsApiResponseLivedata;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy handleApiErrorLiveData;

    public CJRTrainIrctcPageViewModel(MY3jR mCJRTrainRepository) {
        Intrinsics.checkNotNullParameter(mCJRTrainRepository, "mCJRTrainRepository");
        this.mCJRTrainRepository = mCJRTrainRepository;
        this.LOG_TAG = "CJRTrainIrctcPageViewModel";
        this.mIrctcUserStatusApiResponseLiveData = LazyKt.lazy(new Function0() { // from class: N9.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.eGN7m5();
            }
        });
        this.mIrctcBackOptionsApiResponseLivedata = LazyKt.lazy(new Function0() { // from class: N9.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.gUh8W();
            }
        });
        this.mIrctcChangeUserIdApiResponseLiveData = LazyKt.lazy(new Function0() { // from class: N9.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.kYt7w();
            }
        });
        this.mTrainHomeMessageApiResponseLiveData = LazyKt.lazy(new Function0() { // from class: N9.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.uGNMI();
            }
        });
        this.mTrainRecentBookingApiResponseLiveData = LazyKt.lazy(new Function0() { // from class: N9.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.o8XBpFs();
            }
        });
        this.mForgotPasswordApiResponseLiveData = LazyKt.lazy(new Function0() { // from class: N9.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.rJZoEBN();
            }
        });
        this.mShowIrctcBackOptionsProgressBarLivedata = LazyKt.lazy(new Function0() { // from class: N9.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.kwniG();
            }
        });
        this.mShowProgressBar = LazyKt.lazy(new Function0() { // from class: N9.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.eeGvX4e();
            }
        });
        this.handleApiErrorLiveData = LazyKt.lazy(new Function0() { // from class: N9.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CJRTrainIrctcPageViewModel.nTsRtF9();
            }
        });
    }

    public static final AfGFIA eGN7m5() {
        return new AfGFIA();
    }

    public static final AfGFIA eeGvX4e() {
        return new AfGFIA();
    }

    public static final AfGFIA gUh8W() {
        return new AfGFIA();
    }

    public static final AfGFIA kYt7w() {
        return new AfGFIA();
    }

    public static final AfGFIA kwniG() {
        return new AfGFIA();
    }

    public static final AfGFIA nTsRtF9() {
        return new AfGFIA();
    }

    public static final AfGFIA o8XBpFs() {
        return new AfGFIA();
    }

    public static final AfGFIA rJZoEBN() {
        return new AfGFIA();
    }

    public static final AfGFIA uGNMI() {
        return new AfGFIA();
    }

    public final AfGFIA aaT6EaG() {
        return (AfGFIA) this.mTrainRecentBookingApiResponseLiveData.getValue();
    }

    public final void bbHLTg0(HashMap headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.mCJRTrainRepository.aXYSYCVY(this, this, headers);
    }

    public final ZKBAd cS1hSU() {
        return rOicYIrx();
    }

    public final AfGFIA dQccS3() {
        return (AfGFIA) this.mShowProgressBar.getValue();
    }

    public final ZKBAd fxjjp3L() {
        return lRish();
    }

    public final ZKBAd hOufK() {
        return dQccS3();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int statusCode, IJRPaytmDataModel model, NetworkCustomError networkCustomError) {
        String alertTitle;
        String alertMessage;
        NetworkResponse networkResponse;
        byte[] bArr;
        if (model instanceof CJRTrainIrctcBackOptionsApiResponse) {
            rOicYIrx().postValue(Boolean.FALSE);
        } else if (model instanceof CJRTrainOrderStatus) {
            dQccS3().postValue(Boolean.FALSE);
        } else {
            if ((model instanceof CJRTrainMsgResponse) || (model instanceof CJRTrainRecentBooking)) {
                return;
            }
            if (model instanceof CJRTrainForgotPassword) {
                dQccS3().postValue(Boolean.FALSE);
            }
        }
        CJRTrainNetworkErrorModel cJRTrainNetworkErrorModel = new CJRTrainNetworkErrorModel();
        cJRTrainNetworkErrorModel.setmStatusCode(statusCode);
        cJRTrainNetworkErrorModel.setmDataModel(model);
        cJRTrainNetworkErrorModel.setmCustomError(networkCustomError);
        Object cJRNewErrorFormat = new CJRNewErrorFormat();
        if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null && (bArr = networkResponse.data) != null) {
            try {
                cJRNewErrorFormat = new Gson().fromJson(new String(bArr, Charsets.UTF_8), (Class<Object>) CJRNewErrorFormat.class);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        CJRNewErrorFormat cJRNewErrorFormat2 = (CJRNewErrorFormat) cJRNewErrorFormat;
        if (cJRNewErrorFormat2.getStatus() != null && cJRNewErrorFormat2.getStatus().getMessage() != null && !TextUtils.isEmpty(cJRNewErrorFormat2.getStatus().getMessage().getTitle()) && !TextUtils.isEmpty(cJRNewErrorFormat2.getStatus().getMessage().getMessage())) {
            alertTitle = cJRNewErrorFormat2.getStatus().getMessage().getTitle();
            alertMessage = cJRNewErrorFormat2.getStatus().getMessage().getMessage();
        } else if (networkCustomError == null || TextUtils.isEmpty(networkCustomError.getAlertTitle()) || TextUtils.isEmpty(networkCustomError.getAlertMessage())) {
            alertTitle = "";
            alertMessage = "";
        } else {
            alertTitle = networkCustomError.getAlertTitle();
            alertMessage = networkCustomError.getAlertMessage();
        }
        cJRTrainNetworkErrorModel.setmErrorTitle(alertTitle);
        cJRTrainNetworkErrorModel.setmErrorMessage(alertMessage);
        kHUok5hr().postValue(cJRTrainNetworkErrorModel);
    }

    public final void hk3cm(String irctcUserId, String emailOrMobile, boolean isEmail) {
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        Intrinsics.checkNotNullParameter(emailOrMobile, "emailOrMobile");
        dQccS3().postValue(Boolean.TRUE);
        this.mCJRTrainRepository.ivfTYNl(irctcUserId, emailOrMobile, isEmail, this);
    }

    public final AfGFIA kHUok5hr() {
        return (AfGFIA) this.handleApiErrorLiveData.getValue();
    }

    public final AfGFIA lAA5v0F() {
        return (AfGFIA) this.mForgotPasswordApiResponseLiveData.getValue();
    }

    public final ZKBAd lJEvO() {
        return aaT6EaG();
    }

    public final AfGFIA lLajV96G() {
        return (AfGFIA) this.mIrctcBackOptionsApiResponseLivedata.getValue();
    }

    public final AfGFIA lRish() {
        return (AfGFIA) this.mIrctcChangeUserIdApiResponseLiveData.getValue();
    }

    public final ZKBAd m8rcW6() {
        return rGuJugJ();
    }

    public final ZKBAd mO2eijT() {
        return kHUok5hr();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel response) {
        if (response instanceof CJRTrainIrctcBackOptionsApiResponse) {
            rOicYIrx().postValue(Boolean.FALSE);
            lLajV96G().postValue(response);
            return;
        }
        if (response instanceof CJRTrainOrderStatus) {
            dQccS3().postValue(Boolean.FALSE);
            lRish().postValue(response);
            return;
        }
        if (response instanceof CJRTrainMsgResponse) {
            rGuJugJ().postValue(response);
            return;
        }
        if (response instanceof CJRTrainRecentBooking) {
            aaT6EaG().postValue(response);
            return;
        }
        if (response instanceof CJRIRCTCUserStatus) {
            vtWRdB6().postValue(response);
        } else if (response instanceof CJRTrainForgotPassword) {
            dQccS3().postValue(Boolean.FALSE);
            lAA5v0F().postValue(response);
        }
    }

    public final void p5ixf7A(String apiUrl, HashMap headers, CJRTrainIrctcBackOptionsApiRequest requestBody) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        rOicYIrx().postValue(Boolean.TRUE);
        this.mCJRTrainRepository.eLbhX59K(apiUrl, headers, requestBody, this);
    }

    public final void pYrsb(String irctcUserId) {
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        dQccS3().postValue(Boolean.TRUE);
        this.mCJRTrainRepository.eszJ2B0a(irctcUserId, this);
    }

    public final AfGFIA rGuJugJ() {
        return (AfGFIA) this.mTrainHomeMessageApiResponseLiveData.getValue();
    }

    public final AfGFIA rOicYIrx() {
        return (AfGFIA) this.mShowIrctcBackOptionsProgressBarLivedata.getValue();
    }

    public final void t6NhO2(HashMap headers, boolean isReseller) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (isReseller) {
            headers.put(SFConstants.PAYTM_RESELLER, "1");
        }
        this.mCJRTrainRepository.osx7Pl0E(this, this, headers);
    }

    public final void vZ7b2(String apiUrl, HashMap headers, CJRTrainIrctcChangeUserIdApiRequest requestBody) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        dQccS3().postValue(Boolean.TRUE);
        this.mCJRTrainRepository.zDWsfFRp(apiUrl, headers, requestBody, this);
    }

    public final AfGFIA vtWRdB6() {
        return (AfGFIA) this.mIrctcUserStatusApiResponseLiveData.getValue();
    }

    public final ZKBAd xaBTL6e() {
        return vtWRdB6();
    }

    public final ZKBAd zY0gbzI() {
        return lLajV96G();
    }

    public final ZKBAd znIff() {
        return lAA5v0F();
    }
}
