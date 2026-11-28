package Y7;

import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import com.paytmbank.commontools.securesharedprefs.LastSharedPrefData;
import com.paytmbank.commontools.utils.PBLogs;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VX4rr extends SuspendLambda implements Function2 {
    public VX4rr(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VX4rr(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VX4rr((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Object> listEmptyList;
        String str;
        int iIntValue;
        boolean zBooleanValue;
        long jLongValue;
        float fFloatValue;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        if (!BankSharedPrefUtil.getBooleanFromPref$default(bankSharedPrefUtil, "isMigrationDone", false, 2, null)) {
            bankSharedPrefUtil.putBooleanInPref("isMigrationDone", true);
            try {
                List<LastSharedPrefData> listELbhX59K = com.paytmbank.commontools.appmanager.MY3jR.eLbhX59K();
                if (listELbhX59K.isEmpty()) {
                    return Unit.INSTANCE;
                }
                RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
                if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (listEmptyList = bankAppManagerDataProvider.getSharedPrefData(listELbhX59K)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<Object> list = listEmptyList;
                if (list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                int size = listELbhX59K.size();
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ZQB7k.eszJ2B0a[listELbhX59K.get(i10).getSharedPrefType().ordinal()];
                    if (i11 == 1) {
                        try {
                            if (list.get(i10) instanceof String) {
                                Object obj2 = list.get(i10);
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                str = (String) obj2;
                            } else {
                                Object defaultValue = listELbhX59K.get(i10).getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.String");
                                str = (String) defaultValue;
                            }
                        } catch (Exception e10) {
                            String localizedMessage = e10.getLocalizedMessage();
                            if (localizedMessage != null) {
                                PBLogs.INSTANCE.d("SharedPrefMigration", localizedMessage);
                                QChIE25g.eszJ2B0a("Exception Occurs while migrating SharedPref data", "key: " + listELbhX59K.get(i10).getKey() + " || type: STRING", localizedMessage, "SharedPrefMigration", "SharedPrefMigration", 8);
                            }
                            str = "";
                        }
                        BankSharedPrefUtil.INSTANCE.putStringInPref(listELbhX59K.get(i10).getKey(), str);
                    } else if (i11 == 2) {
                        try {
                            if (list.get(i10) instanceof Integer) {
                                Object obj3 = list.get(i10);
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                                iIntValue = ((Integer) obj3).intValue();
                            } else {
                                Object defaultValue2 = listELbhX59K.get(i10).getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue2, "null cannot be cast to non-null type kotlin.Int");
                                iIntValue = ((Integer) defaultValue2).intValue();
                            }
                        } catch (Exception e11) {
                            String localizedMessage2 = e11.getLocalizedMessage();
                            if (localizedMessage2 != null) {
                                PBLogs.INSTANCE.d("SharedPrefMigration", localizedMessage2);
                                QChIE25g.eszJ2B0a("Exception Occurs while migrating SharedPref data", "key: " + listELbhX59K.get(i10).getKey() + " || type: INT", localizedMessage2, "SharedPrefMigration", "SharedPrefMigration", 8);
                            }
                            iIntValue = 0;
                        }
                        BankSharedPrefUtil.INSTANCE.putIntInPref(listELbhX59K.get(i10).getKey(), iIntValue);
                    } else if (i11 == 3) {
                        try {
                            if (list.get(i10) instanceof Boolean) {
                                Object obj4 = list.get(i10);
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                                zBooleanValue = ((Boolean) obj4).booleanValue();
                            } else {
                                Object defaultValue3 = listELbhX59K.get(i10).getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue3, "null cannot be cast to non-null type kotlin.Boolean");
                                zBooleanValue = ((Boolean) defaultValue3).booleanValue();
                            }
                        } catch (Exception e12) {
                            String localizedMessage3 = e12.getLocalizedMessage();
                            if (localizedMessage3 != null) {
                                PBLogs.INSTANCE.d("SharedPrefMigration", localizedMessage3);
                                QChIE25g.eszJ2B0a("Exception Occurs while migrating SharedPref data", "key: " + listELbhX59K.get(i10).getKey() + " || type: BOOLEAN", localizedMessage3, "SharedPrefMigration", "SharedPrefMigration", 8);
                            }
                            zBooleanValue = false;
                        }
                        BankSharedPrefUtil.INSTANCE.putBooleanInPref(listELbhX59K.get(i10).getKey(), zBooleanValue);
                    } else if (i11 == 4) {
                        try {
                            if (list.get(i10) instanceof Long) {
                                Object obj5 = list.get(i10);
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Long");
                                jLongValue = ((Long) obj5).longValue();
                            } else {
                                Object defaultValue4 = listELbhX59K.get(i10).getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue4, "null cannot be cast to non-null type kotlin.Long");
                                jLongValue = ((Long) defaultValue4).longValue();
                            }
                        } catch (Exception e13) {
                            String localizedMessage4 = e13.getLocalizedMessage();
                            if (localizedMessage4 != null) {
                                PBLogs.INSTANCE.d("SharedPrefMigration", localizedMessage4);
                                QChIE25g.eszJ2B0a("Exception Occurs while migrating SharedPref data", "key: " + listELbhX59K.get(i10).getKey() + " || type: LONG", localizedMessage4, "SharedPrefMigration", "SharedPrefMigration", 8);
                            }
                            jLongValue = 0;
                        }
                        BankSharedPrefUtil.INSTANCE.putLongInPref(listELbhX59K.get(i10).getKey(), jLongValue);
                    } else {
                        if (i11 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        try {
                            if (list.get(i10) instanceof Float) {
                                Object obj6 = list.get(i10);
                                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Float");
                                fFloatValue = ((Float) obj6).floatValue();
                            } else {
                                Object defaultValue5 = listELbhX59K.get(i10).getDefaultValue();
                                Intrinsics.checkNotNull(defaultValue5, "null cannot be cast to non-null type kotlin.Float");
                                fFloatValue = ((Float) defaultValue5).floatValue();
                            }
                        } catch (Exception e14) {
                            String localizedMessage5 = e14.getLocalizedMessage();
                            if (localizedMessage5 != null) {
                                PBLogs.INSTANCE.d("SharedPrefMigration", localizedMessage5);
                                QChIE25g.eszJ2B0a("Exception Occurs while migrating SharedPref data", "key: " + listELbhX59K.get(i10).getKey() + " || type: FLOAT", localizedMessage5, "SharedPrefMigration", "SharedPrefMigration", 8);
                            }
                            fFloatValue = 0.0f;
                        }
                        BankSharedPrefUtil.INSTANCE.putFloatInPref(listELbhX59K.get(i10).getKey(), fFloatValue);
                    }
                }
                QChIE25g.eszJ2B0a("SharedPref Migration Completed", "totalMigratedKeys: " + list.size(), null, "SharedPrefMigration", "SharedPrefMigration", 12);
            } catch (Exception e15) {
                String localizedMessage6 = e15.getLocalizedMessage();
                if (localizedMessage6 != null) {
                    PBLogs.INSTANCE.d("SharedPrefMigration", localizedMessage6);
                    QChIE25g.eszJ2B0a("Exception Occurs while migrating SharedPref data", null, localizedMessage6, "SharedPrefMigration", "SharedPrefMigration", 10);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
