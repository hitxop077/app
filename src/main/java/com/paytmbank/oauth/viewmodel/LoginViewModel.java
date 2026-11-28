package com.paytmbank.oauth.viewmodel;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.oauth.OauthModule;
import com.paytmbank.oauth.utils.DeviceBindingUtils;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import p497q7.SFMiYa;
import p588t8.Data;
import p588t8.LoginTokenResModel;
import p588t8.ResponseData;
import p588t8.WorkflowInitiationResModel;
import p765z8.DefaultInfoModel;
import p765z8.FetchUserDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LoginViewModel extends Q5YIo {
    public static final MY3jR vskcqLTQ = new MY3jR(null);
    public final ZKBAd fdmP9GD;
    public final AfGFIA gmzPK;
    public final AfGFIA njNibPNp;
    public final ZKBAd vo5p9AUA;
    public final AfGFIA xINpNt2d;
    public final ZKBAd zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: com.paytmbank.oauth.viewmodel.LoginViewModel$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1274AAnYcst extends AAnYcst {
            public final boolean eszJ2B0a;

            public C1274AAnYcst(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1274AAnYcst) && this.eszJ2B0a == ((C1274AAnYcst) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "Loading(isLoading=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String responseCode, String responseMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(responseCode, "responseCode");
                Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
                this.eszJ2B0a = responseCode;
                this.aXYSYCVY = responseMessage;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(responseCode=" + this.eszJ2B0a + ", responseMessage=" + this.aXYSYCVY + ")";
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends LNd998w {
            public final boolean eszJ2B0a;

            public AAnYcst(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "Loading(isLoading=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends LNd998w {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String responseCode, String responseMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(responseCode, "responseCode");
                Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
                this.eszJ2B0a = responseCode;
                this.aXYSYCVY = responseMessage;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(responseCode=" + this.eszJ2B0a + ", responseMessage=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends LNd998w {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }
        }

        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ ResponseData $responseData;
        public int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PBNetworkCommonApiListener {
            public final /* synthetic */ LoginViewModel njNibPNp;
            public final /* synthetic */ Context vo5p9AUA;

            public MY3jR(LoginViewModel loginViewModel, Context context) {
                this.njNibPNp = loginViewModel;
                this.vo5p9AUA = context;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                this.njNibPNp.gmzPK.setValue(new RFQ3AA8.AAnYcst(false));
                Pair pairOsx7Pl0E = pBNetworkCustomError != null ? C8.LNd998w.eszJ2B0a.osx7Pl0E(pBNetworkCustomError) : new Pair("", "");
                this.njNibPNp.gmzPK.setValue(new RFQ3AA8.MY3jR((String) pairOsx7Pl0E.getFirst(), (String) pairOsx7Pl0E.getSecond()));
                Object first = pairOsx7Pl0E.getFirst();
                Object second = pairOsx7Pl0E.getSecond();
                Objects.toString(first);
                Objects.toString(second);
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                this.njNibPNp.gmzPK.setValue(new RFQ3AA8.AAnYcst(false));
                Objects.toString(pBNetworkDataModel);
                if (pBNetworkDataModel == null) {
                    this.njNibPNp.gmzPK.setValue(new RFQ3AA8.MY3jR("", ""));
                    return;
                }
                LoginViewModel loginViewModel = this.njNibPNp;
                Context context = this.vo5p9AUA;
                if (!(pBNetworkDataModel instanceof LoginTokenResModel)) {
                    loginViewModel.gmzPK.setValue(new RFQ3AA8.MY3jR("", ""));
                    return;
                }
                LoginTokenResModel loginTokenResModel = (LoginTokenResModel) pBNetworkDataModel;
                loginTokenResModel.getStatus();
                C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "status [" + loginTokenResModel.getStatus() + "] | responseCode [" + loginTokenResModel.getResponseCode() + "]", null, null, jGfEYZZVjlBl.dtw, 6, null);
                if (StringsKt.equals("success", loginTokenResModel.getStatus(), true)) {
                    loginViewModel.p5ixf7A(context, loginTokenResModel.getResourceOwnerId(), loginTokenResModel.getData());
                    return;
                }
                AfGFIA afGFIA = loginViewModel.gmzPK;
                String responseCode = loginTokenResModel.getResponseCode();
                if (responseCode == null) {
                    responseCode = "";
                }
                String message = loginTokenResModel.getMessage();
                afGFIA.setValue(new RFQ3AA8.MY3jR(responseCode, message != null ? message : ""));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Context context, ResponseData responseData, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$responseData = responseData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LoginViewModel.this.new N1vNRFSd(this.$context, this.$responseData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginViewModel.this.gmzPK.setValue(new RFQ3AA8.AAnYcst(true));
            p558s8.AAnYcst aAnYcst = p558s8.AAnYcst.eszJ2B0a;
            Context context = this.$context;
            aAnYcst.zDWsfFRp(context, new MY3jR(LoginViewModel.this, context), this.$responseData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public final boolean eszJ2B0a;

            public AAnYcst(boolean z10) {
                super(null);
                this.eszJ2B0a = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
            }

            public final boolean eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "Loading(isLoading=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public final String aXYSYCVY;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String responseCode, String responseMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(responseCode, "responseCode");
                Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
                this.eszJ2B0a = responseCode;
                this.aXYSYCVY = responseMessage;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Error(responseCode=" + this.eszJ2B0a + ", responseMessage=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytmbank.oauth.viewmodel.LoginViewModel$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1275RFQ3AA8 extends RFQ3AA8 {
            public static final C1275RFQ3AA8 eszJ2B0a = new C1275RFQ3AA8();

            public C1275RFQ3AA8() {
                super(null);
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        public int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PBNetworkCommonApiListener {
            public final /* synthetic */ LoginViewModel njNibPNp;

            public MY3jR(LoginViewModel loginViewModel) {
                this.njNibPNp = loginViewModel;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                this.njNibPNp.xINpNt2d.setValue(new LNd998w.AAnYcst(false));
                Pair pairOsx7Pl0E = pBNetworkCustomError != null ? C8.LNd998w.eszJ2B0a.osx7Pl0E(pBNetworkCustomError) : new Pair("", "");
                this.njNibPNp.xINpNt2d.setValue(new LNd998w.MY3jR((String) pairOsx7Pl0E.getFirst(), (String) pairOsx7Pl0E.getSecond()));
                Object first = pairOsx7Pl0E.getFirst();
                Object second = pairOsx7Pl0E.getSecond();
                Objects.toString(first);
                Objects.toString(second);
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                this.njNibPNp.gmzPK.setValue(new RFQ3AA8.AAnYcst(false));
                Objects.toString(pBNetworkDataModel);
                if (pBNetworkDataModel == null) {
                    this.njNibPNp.njNibPNp.setValue(new AAnYcst.MY3jR("", ""));
                    return;
                }
                LoginViewModel loginViewModel = this.njNibPNp;
                if (pBNetworkDataModel instanceof FetchUserDetailsModel) {
                    loginViewModel.pYrsb((FetchUserDetailsModel) pBNetworkDataModel);
                } else {
                    loginViewModel.njNibPNp.setValue(new AAnYcst.MY3jR("", ""));
                }
            }
        }

        public W7Cnq5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LoginViewModel.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginViewModel.this.xINpNt2d.setValue(new LNd998w.AAnYcst(true));
            p558s8.AAnYcst.eszJ2B0a.ivfTYNl(new MY3jR(LoginViewModel.this));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $password;
        public final /* synthetic */ String $userName;
        public int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PBNetworkCommonApiListener {
            public final /* synthetic */ LoginViewModel njNibPNp;
            public final /* synthetic */ Context vo5p9AUA;

            public MY3jR(LoginViewModel loginViewModel, Context context) {
                this.njNibPNp = loginViewModel;
                this.vo5p9AUA = context;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                this.njNibPNp.njNibPNp.setValue(new AAnYcst.C1274AAnYcst(false));
                Pair pairOsx7Pl0E = pBNetworkCustomError != null ? C8.LNd998w.eszJ2B0a.osx7Pl0E(pBNetworkCustomError) : new Pair("", "");
                this.njNibPNp.njNibPNp.setValue(new AAnYcst.MY3jR((String) pairOsx7Pl0E.getFirst(), (String) pairOsx7Pl0E.getSecond()));
                Object first = pairOsx7Pl0E.getFirst();
                Object second = pairOsx7Pl0E.getSecond();
                Objects.toString(first);
                Objects.toString(second);
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                String authCode;
                this.njNibPNp.njNibPNp.setValue(new AAnYcst.C1274AAnYcst(false));
                if (pBNetworkDataModel == null) {
                    this.njNibPNp.njNibPNp.setValue(new AAnYcst.MY3jR("", ""));
                    return;
                }
                LoginViewModel loginViewModel = this.njNibPNp;
                Context context = this.vo5p9AUA;
                if (!(pBNetworkDataModel instanceof WorkflowInitiationResModel)) {
                    loginViewModel.njNibPNp.setValue(new AAnYcst.MY3jR("", ""));
                    return;
                }
                pBNetworkDataModel.toString();
                WorkflowInitiationResModel workflowInitiationResModel = (WorkflowInitiationResModel) pBNetworkDataModel;
                C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "status [" + workflowInitiationResModel.getStatus() + "] | responseCode [" + workflowInitiationResModel.getResponseCode() + "]", null, null, "bank-oauth/ext/v1/workflow/initiate | onApiSuccess", 6, null);
                if (StringsKt.equals("success", workflowInitiationResModel.getStatus(), true) && Intrinsics.areEqual("2001", workflowInitiationResModel.getResponseCode())) {
                    if (workflowInitiationResModel.getResponseData() == null || (authCode = workflowInitiationResModel.getResponseData().getAuthCode()) == null || authCode.length() == 0) {
                        loginViewModel.njNibPNp.setValue(new AAnYcst.MY3jR("", ""));
                        return;
                    } else {
                        loginViewModel.n40GqHTQ(context, workflowInitiationResModel.getResponseData());
                        return;
                    }
                }
                AfGFIA afGFIA = loginViewModel.njNibPNp;
                String responseCode = workflowInitiationResModel.getResponseCode();
                if (responseCode == null) {
                    responseCode = "";
                }
                String message = workflowInitiationResModel.getMessage();
                afGFIA.setValue(new AAnYcst.MY3jR(responseCode, message != null ? message : ""));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Context context, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$userName = str;
            this.$password = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LoginViewModel.this.new XbU7b(this.$context, this.$userName, this.$password, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginViewModel.this.njNibPNp.setValue(new AAnYcst.C1274AAnYcst(true));
            p558s8.AAnYcst aAnYcst = p558s8.AAnYcst.eszJ2B0a;
            Context context = this.$context;
            aAnYcst.eLbhX59K(context, new MY3jR(LoginViewModel.this, context), this.$userName, this.$password);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LoginViewModel() {
        AfGFIA afGFIA = new AfGFIA(new AAnYcst.C1274AAnYcst(false));
        this.njNibPNp = afGFIA;
        this.vo5p9AUA = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA(new RFQ3AA8.AAnYcst(false));
        this.gmzPK = afGFIA2;
        this.zYD7SXW6 = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA(new LNd998w.AAnYcst(false));
        this.xINpNt2d = afGFIA3;
        this.fdmP9GD = afGFIA3;
    }

    public final ZKBAd hk3cm() {
        return this.fdmP9GD;
    }

    public final ZKBAd i8UtiT() {
        return this.vo5p9AUA;
    }

    public final void n40GqHTQ(Context context, ResponseData responseData) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceBindingUtils.INSTANCE.setDebExist(true);
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(context, responseData, null), 3, null);
    }

    public final void p5ixf7A(Context context, String str, Data data) {
        if (data == null) {
            this.gmzPK.setValue(new RFQ3AA8.MY3jR("", ""));
            return;
        }
        B8.MY3jR mY3jR = B8.MY3jR.eszJ2B0a;
        mY3jR.zDWsfFRp(context, "userId", str, true);
        mY3jR.zDWsfFRp(context, "sso_token=", data.getAccessToken(), true);
        mY3jR.zDWsfFRp(context, "key_bank_token", data.getAccessToken(), true);
        mY3jR.zDWsfFRp(context, "sso_token_expire", data.getExpires(), true);
        mY3jR.zDWsfFRp(context, "log_id_token", data.getLogIdToken(), true);
        mY3jR.zDWsfFRp(context, "log_id_token_expire", data.getLogIdTokenExpires(), true);
        this.gmzPK.setValue(RFQ3AA8.C1275RFQ3AA8.eszJ2B0a);
    }

    public final void pYrsb(FetchUserDetailsModel fetchUserDetailsModel) {
        String firstName;
        String lastName;
        String email;
        String phone;
        String dob;
        String displayName;
        Boolean boolIsKyc;
        String gender;
        Context applicationContext = OauthModule.getOathDataProvider().getApplicationContext();
        B8.MY3jR mY3jR = B8.MY3jR.eszJ2B0a;
        String userId = fetchUserDetailsModel.getUserId();
        String str = "";
        if (userId == null) {
            userId = "";
        }
        mY3jR.zDWsfFRp(applicationContext, "userId", userId, true);
        DefaultInfoModel defaultInfo = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo == null || (firstName = defaultInfo.getFirstName()) == null) {
            firstName = "";
        }
        mY3jR.zDWsfFRp(applicationContext, SFMiYa.KEY_SIGN_UP_FIRST_NAME, firstName, true);
        DefaultInfoModel defaultInfo2 = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo2 == null || (lastName = defaultInfo2.getLastName()) == null) {
            lastName = "";
        }
        mY3jR.zDWsfFRp(applicationContext, SFMiYa.KEY_SIGN_UP_LAST_NAME, lastName, true);
        DefaultInfoModel defaultInfo3 = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo3 == null || (email = defaultInfo3.getEmail()) == null) {
            email = "";
        }
        mY3jR.zDWsfFRp(applicationContext, "email", email, true);
        DefaultInfoModel defaultInfo4 = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo4 == null || (phone = defaultInfo4.getPhone()) == null) {
            phone = "";
        }
        mY3jR.zDWsfFRp(applicationContext, "mobile", phone, true);
        DefaultInfoModel defaultInfo5 = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo5 == null || (dob = defaultInfo5.getDob()) == null) {
            dob = "";
        }
        mY3jR.zDWsfFRp(applicationContext, "dob", dob, true);
        DefaultInfoModel defaultInfo6 = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo6 == null || (displayName = defaultInfo6.getDisplayName()) == null) {
            displayName = "";
        }
        mY3jR.zDWsfFRp(applicationContext, "display_name", displayName, true);
        DefaultInfoModel defaultInfo7 = fetchUserDetailsModel.getDefaultInfo();
        if (defaultInfo7 != null && (gender = defaultInfo7.getGender()) != null) {
            str = gender;
        }
        mY3jR.zDWsfFRp(applicationContext, "gender", str, true);
        DefaultInfoModel defaultInfo8 = fetchUserDetailsModel.getDefaultInfo();
        mY3jR.eLbhX59K(applicationContext, SFMiYa.IS_KYC, (defaultInfo8 == null || (boolIsKyc = defaultInfo8.isKyc()) == null) ? false : boolIsKyc.booleanValue(), true);
        C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "user details fetched", null, null, "bank-oauth/ext/v2/user | updateUserDetails", 6, null);
        this.xINpNt2d.setValue(LNd998w.RFQ3AA8.eszJ2B0a);
    }

    public final void ueK9oLv(Context context, String userName, String password) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(context, userName, password, null), 3, null);
    }

    public final void vY04b() {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
    }

    public final ZKBAd vZ7b2() {
        return this.zYD7SXW6;
    }
}
