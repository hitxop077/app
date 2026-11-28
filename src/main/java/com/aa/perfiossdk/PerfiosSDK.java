package com.aa.perfiossdk;

import android.content.Context;
import android.content.Intent;
import com.aa.AnumatiStartActivity;
import com.aa.PerfiosSDKCallback;
import com.aa.db.AnumatiDatabase;
import com.aa.db.AnumatiTransaction;
import com.aa.db.dao.AnumatiTransactionsDao;
import com.aa.perfiossdk.beans.AnalyzeDataRes;
import com.aa.perfiossdk.beans.CrashAnalyticsReq;
import com.aa.perfiossdk.beans.CrashAnalyticsRes;
import com.aa.perfiossdk.beans.DataRefReq;
import com.aa.perfiossdk.beans.RegisterConsentReq;
import com.aa.perfiossdk.beans.RegisterConsentRes;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PerfiosSDK {
    private static final String TAG = "PerfiosActivity";
    private static AnumatiDatabase anumatiDB;
    private static AnumatiTransactionsDao dao;
    private static Environment env;
    private static KoinModule koinModule;
    private static Ra.RFQ3AA8 mAnalysisDaoDisposable;
    private static AnumatiListener mAnumatiListener;
    private static IntegrationAPI mApiService;
    private static Ra.AAnYcst mCompositeDisposable;
    private static PerfiosSDKCallback mListener;
    private static PerfiosSDK perfiosSDKInstance;
    private Context mContext;

    /* JADX INFO: renamed from: com.aa.perfiossdk.PerfiosSDK$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$aa$perfiossdk$PerfiosSDK$RequestType;

        static {
            int[] iArr = new int[RequestType.values().length];
            $SwitchMap$com$aa$perfiossdk$PerfiosSDK$RequestType = iArr;
            try {
                iArr[RequestType.INITIATE_SDK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$aa$perfiossdk$PerfiosSDK$RequestType[RequestType.ANALYZE_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Environment {
        QA,
        UAT,
        PROD
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RequestType {
        INITIATE_SDK,
        REGISTER_CONSENT,
        ANALYZE_DATA
    }

    private PerfiosSDK(Context context, PerfiosSDKCallback perfiosSDKCallback, Environment environment) {
        try {
            if (perfiosSDKCallback == null || environment == null) {
                throw new NullPointerException();
            }
            this.mContext = context;
            mListener = perfiosSDKCallback;
            env = environment;
            AnumatiDatabase anumatiDBClient = AnumatiDBClient.getInstance(context);
            anumatiDB = anumatiDBClient;
            dao = anumatiDBClient.anumatiTransactionDao();
            mCompositeDisposable = new Ra.AAnYcst();
            mApiService = RetrofitClient.getApiService(PerfiosUtil.getEnvironmentURL(environment));
            mAnumatiListener = new AnumatiListener(perfiosSDKCallback);
            KoinModule koinModule2 = new KoinModule();
            koinModule = koinModule2;
            koinModule2.initialize(this.mContext.getApplicationContext());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearLocalData() {
        Ra.RFQ3AA8 rfq3aa8 = mAnalysisDaoDisposable;
        if (rfq3aa8 != null && !rfq3aa8.isDisposed()) {
            mAnalysisDaoDisposable.dispose();
        }
        try {
            mCompositeDisposable.zDWsfFRp(dao.deleteLocalData().oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).osx7Pl0E(new Ta.LNd998w() { // from class: com.aa.perfiossdk.RFQ3AA8
                @Override // Ta.LNd998w
                public final void accept(Object obj) {
                    ((Integer) obj).toString();
                }
            }, new Ta.LNd998w() { // from class: com.aa.perfiossdk.LNd998w
                @Override // Ta.LNd998w
                public final void accept(Object obj) {
                    PerfiosSDK.aXYSYCVY((Throwable) obj);
                }
            }));
        } catch (Exception e10) {
            notifyError("", "AnalyzeData: Error occurred while clearing local data", e10.toString());
        }
    }

    public static /* synthetic */ void eLbhX59K(final HashMap map, List list) {
        if (list == null || list.size() < 1) {
            notifyError((String) map.get("client_txn_id"), "AnalyzeData: No data available in local storage", "");
            return;
        }
        List list2 = (List) list.stream().filter(new Predicate() { // from class: com.aa.perfiossdk.N1vNRFSd
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((AnumatiTransaction) obj).getDob().equals(map.get("user_sign").toString());
            }
        }).collect(Collectors.toList());
        if (list2 == null || list2.size() < 1) {
            notifyError((String) map.get("client_txn_id"), "AnalyzeData: User signature mismatch", "");
        } else {
            sendToService(list2, map);
        }
    }

    public static Environment getEnv() {
        return env;
    }

    public static PerfiosSDK getInstance(Context context, PerfiosSDKCallback perfiosSDKCallback, Environment environment) {
        if (perfiosSDKInstance == null) {
            perfiosSDKInstance = new PerfiosSDK(context, perfiosSDKCallback, environment);
        }
        return perfiosSDKInstance;
    }

    private Boolean isDataValid(RequestType requestType, HashMap<String, Object> map) {
        String[] strArr = {"client_txn_id", "customer.mobile_no", "deep_link_url"};
        String[] strArr2 = {"client_txn_id", "source", "consentId", "user_sign"};
        map.toString();
        if (map.keySet().size() < 1) {
            return Boolean.FALSE;
        }
        int i10 = AnonymousClass4.$SwitchMap$com$aa$perfiossdk$PerfiosSDK$RequestType[requestType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 && !map.keySet().containsAll(Arrays.asList(strArr2))) {
                Arrays.asList(strArr2).removeAll(map.keySet());
                return Boolean.FALSE;
            }
        } else if (!map.keySet().containsAll(Arrays.asList(strArr))) {
            Arrays.asList(strArr).removeAll(map.keySet());
            return Boolean.FALSE;
        }
        Iterator<String> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (map.get(it2.next()) == null) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyError(String str, String str2, String str3) {
        try {
            mListener.onError(str, str2, str3);
            reportErrorAnalytics(str, str2, str3);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyResponse(String str, RequestType requestType, String str2) {
        try {
            mListener.onResponse(str, requestType, str2);
        } catch (Exception unused) {
        }
    }

    public static void reportErrorAnalytics(String str, String str2, String str3) {
        try {
            mCompositeDisposable.zDWsfFRp((Ra.RFQ3AA8) mApiService.postCrashAnalytics("300e3826-8a51-400b-a2cc-266a600a5583", new CrashAnalyticsReq("TIMESTAMP", str, new DeviceDetails().getErrorMessage(str2, str3))).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).rjljd6i(new p269io.reactivex.rxjava3.observers.MY3jR() { // from class: com.aa.perfiossdk.PerfiosSDK.3
                @Override // Qa.AXWzg4r
                public void onSuccess(CrashAnalyticsRes crashAnalyticsRes) {
                    Objects.toString(crashAnalyticsRes);
                }

                @Override // Qa.AXWzg4r
                public void onError(Throwable th2) {
                }
            }));
        } catch (Exception unused) {
        }
    }

    private static void sendToService(List<AnumatiTransaction> list, final HashMap<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        for (AnumatiTransaction anumatiTransaction : list) {
            DataRefReq dataRefReq = new DataRefReq();
            String string = UUID.randomUUID().toString();
            dataRefReq.setFipId(anumatiTransaction.getFipId());
            dataRefReq.setTransactionId(string);
            dataRefReq.setLinkRefNo(anumatiTransaction.getLinkRefNumber());
            dataRefReq.setMaskedAccNo(anumatiTransaction.getMaskedAccNo());
            try {
                File fileCreateTempFile = File.createTempFile(anumatiTransaction.getFipId() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + anumatiTransaction.getMaskedAccNo(), ".txt");
                new FileOutputStream(fileCreateTempFile).write(anumatiTransaction.getTxns().getBytes());
                arrayList.add(PerfiosUtil.createMultipartBody(fileCreateTempFile, anumatiTransaction.getLinkRefNumber()));
                arrayList2.add(dataRefReq);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
        map2.put("client_txn_id", RequestBody.create(((String) map.get("client_txn_id")).getBytes()));
        map2.put("source", RequestBody.create("client".getBytes()));
        map2.put("consentId", RequestBody.create(((String) map.get("consentId")).getBytes()));
        map2.put("user_sign", RequestBody.create(((String) map.get("user_sign")).getBytes()));
        map2.put("from_date", RequestBody.create(list.get(0).getFiFromDate().getBytes()));
        map2.put("to_date", RequestBody.create(list.get(0).getFiToDate().getBytes()));
        map2.put("data_reference", RequestBody.create(new Gson().toJson(arrayList2).getBytes()));
        if (map.get("pass_through_params") != null) {
            map2.put("pass_through_params", RequestBody.create(((HashMap) map.get("pass_through_params")).toString().getBytes()));
        }
        try {
            mCompositeDisposable.zDWsfFRp((Ra.RFQ3AA8) mApiService.postAnalyzeData("300e3826-8a51-400b-a2cc-266a600a5583", arrayList, map2).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).rjljd6i(new p269io.reactivex.rxjava3.observers.MY3jR() { // from class: com.aa.perfiossdk.PerfiosSDK.2
                @Override // Qa.AXWzg4r
                public void onError(Throwable th2) {
                    PerfiosSDK.notifyError((String) map.get("client_txn_id"), "AnalyzeData: Something went wrong while sending data for analyzing", th2.toString());
                }

                @Override // Qa.AXWzg4r
                public void onSuccess(AnalyzeDataRes analyzeDataRes) {
                    PerfiosSDK.notifyResponse((String) map.get("client_txn_id"), RequestType.ANALYZE_DATA, new Gson().toJson(analyzeDataRes));
                    if (PerfiosUtil.isNullOrEmpty(analyzeDataRes.getErrorMessage())) {
                        PerfiosSDK.clearLocalData();
                        return;
                    }
                    PerfiosSDK.notifyError((String) map.get("client_txn_id"), "AnalyzeData: Something went wrong while sending data for analyzing, Error" + analyzeDataRes.getErrorMessage(), "");
                }
            }));
        } catch (Exception e11) {
            notifyError((String) map.get("client_txn_id"), "AnalyzeData: Something went wrong while sending data for analyzing", e11.toString());
        }
    }

    public void analyzeData(final HashMap<String, Object> map) {
        if (!isDataValid(RequestType.ANALYZE_DATA, map).booleanValue()) {
            notifyError((String) map.get("client_txn_id"), "AnalyzeData: Mandatory Fields not passed", "");
            return;
        }
        try {
            Ra.RFQ3AA8 rfq3aa8Q1ORKN = dao.getAllForAnalysis().mTWLV(p014ab.MY3jR.zDWsfFRp()).osx7Pl0E(Pa.AAnYcst.zDWsfFRp()).q1ORKN(new Ta.LNd998w() { // from class: com.aa.perfiossdk.MY3jR
                @Override // Ta.LNd998w
                public final void accept(Object obj) {
                    PerfiosSDK.eLbhX59K(map, (List) obj);
                }
            }, new Ta.LNd998w() { // from class: com.aa.perfiossdk.AAnYcst
                @Override // Ta.LNd998w
                public final void accept(Object obj) {
                    PerfiosSDK.notifyError((String) map.get("client_txn_id"), "AnalyzeData: Error occurred while fetching local data for analysis", ((Throwable) obj).toString());
                }
            });
            mAnalysisDaoDisposable = rfq3aa8Q1ORKN;
            mCompositeDisposable.zDWsfFRp(rfq3aa8Q1ORKN);
        } catch (Exception e10) {
            notifyError((String) map.get("client_txn_id"), "AnalyzeData: Error occurred while fetching local data for analysis", e10.toString());
        }
    }

    public void clearData() {
        if (mCompositeDisposable != null || !mAnalysisDaoDisposable.isDisposed()) {
            mCompositeDisposable.dispose();
        }
        this.mContext = null;
        mListener = null;
        env = null;
        perfiosSDKInstance = null;
    }

    public void initiateAA(HashMap<String, Object> map) {
        if (!isDataValid(RequestType.INITIATE_SDK, map).booleanValue()) {
            notifyError((String) map.get("client_txn_id"), "InitiateSDK: Mandatory Fields not passed", "");
            return;
        }
        try {
            Intent intent = new Intent(this.mContext, (Class<?>) AnumatiStartActivity.class);
            intent.putExtra(PassbookAppUtils.TYPE_PHONENUMBER, (String) map.get("customer.mobile_no"));
            intent.putExtra("CALLBACK", mAnumatiListener);
            intent.putExtra("TRANSACTIONID", (String) map.get("client_txn_id"));
            intent.putExtra("CALLBACKURL", (String) map.get("deep_link_url"));
            intent.putExtra("ENVIRONMENT", env.toString());
            this.mContext.startActivity(intent);
        } catch (Exception e10) {
            notifyError("", "initiateAA: Error occurred while starting activity", e10.toString());
        }
    }

    public void registerConsent(final HashMap<String, Object> map) {
        try {
            Gson gson = new Gson();
            RegisterConsentReq registerConsentReq = (RegisterConsentReq) gson.fromJson(gson.toJson(map), RegisterConsentReq.class);
            if (!registerConsentReq.hasAllMandatoryFields()) {
                notifyError((String) map.get("client_txn_id"), "RegisterConsent: Mandatory Fields not passed", "");
                return;
            }
            try {
                mCompositeDisposable.zDWsfFRp((Ra.RFQ3AA8) mApiService.postRegisterConsent("300e3826-8a51-400b-a2cc-266a600a5583", registerConsentReq).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).rjljd6i(new p269io.reactivex.rxjava3.observers.MY3jR() { // from class: com.aa.perfiossdk.PerfiosSDK.1
                    @Override // Qa.AXWzg4r
                    public void onError(Throwable th2) {
                        PerfiosSDK.notifyError((String) map.get("client_txn_id"), "RegisterConsent: Something went wrong while registering consent", th2.toString());
                    }

                    @Override // Qa.AXWzg4r
                    public void onSuccess(RegisterConsentRes registerConsentRes) {
                        PerfiosSDK.notifyResponse((String) map.get("client_txn_id"), RequestType.REGISTER_CONSENT, new Gson().toJson(registerConsentRes));
                        if (PerfiosUtil.isNullOrEmpty(registerConsentRes.getErrorMessage())) {
                            return;
                        }
                        PerfiosSDK.notifyError((String) map.get("client_txn_id"), "RegisterConsent: Something went wrong while registering consent", new Gson().toJson(registerConsentRes));
                    }
                }));
            } catch (Exception e10) {
                notifyError((String) map.get("client_txn_id"), "RegisterConsent: Something went wrong while registering consent", e10.toString());
            }
        } catch (JsonSyntaxException e11) {
            notifyError((String) map.get("client_txn_id"), "RegisterConsent: Invalid request data", e11.toString());
            throw new RuntimeException(e11);
        }
    }

    public static /* synthetic */ void aXYSYCVY(Throwable th2) {
    }
}
