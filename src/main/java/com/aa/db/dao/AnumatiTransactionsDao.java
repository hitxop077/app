package com.aa.db.dao;

import Qa.N1vNRFSd;
import Qa.NUIvmoc;
import androidx.lifecycle.ZKBAd;
import com.aa.db.AnumatiTransaction;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u000bH'¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u000bH'¢\u0006\u0004\b\u0019\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000f\u001a\u00020\u000bH'¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u001d\u0010\u001bJ\u001b\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u001eH'¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180!H'¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/aa/db/dao/AnumatiTransactionsDao;", "", "Landroidx/lifecycle/ZKBAd;", "", "Lcom/aa/db/AnumatiTransaction;", "getAll", "()Landroidx/lifecycle/ZKBAd;", "anumatiTransaction", "", "addTransaction", "(Lcom/aa/db/AnumatiTransaction;)V", "", "consentId", "checkConsentIdMatch", "(Ljava/lang/String;)Ljava/util/List;", "maskedAccountNumber", "getConsentId", "(Ljava/lang/String;)Ljava/lang/String;", "", "getBalanceSum", "()Ljava/lang/Double;", "consentIds", "getBalanceSumFiltered", "(Ljava/lang/String;)Ljava/lang/Double;", "", "isBalanceExist", "()Ljava/lang/Integer;", "(Ljava/lang/String;)Ljava/lang/Integer;", "deleteAccount", "deleteAllBasedOnConsentId", "LQa/N1vNRFSd;", "getAllForAnalysis", "()LQa/N1vNRFSd;", "LQa/NUIvmoc;", "deleteLocalData", "()LQa/NUIvmoc;", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface AnumatiTransactionsDao {
    void addTransaction(AnumatiTransaction anumatiTransaction);

    List<AnumatiTransaction> checkConsentIdMatch(String consentId);

    Integer deleteAccount(String maskedAccountNumber);

    Integer deleteAllBasedOnConsentId(String consentId);

    NUIvmoc<Integer> deleteLocalData();

    ZKBAd getAll();

    N1vNRFSd<List<AnumatiTransaction>> getAllForAnalysis();

    Double getBalanceSum();

    Double getBalanceSumFiltered(String consentIds);

    String getConsentId(String maskedAccountNumber);

    Integer isBalanceExist();

    Integer isBalanceExist(String consentIds);
}
