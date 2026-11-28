package com.aa.cryptography.viewmodel;

import X9.N1vNRFSd;
import com.aa.cryptography.repository.CryptographyRepo;
import com.aa.db.dao.AnumatiTransactionsDao;
import p134eb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CryptographyViewModel_Factory implements N1vNRFSd {
    private final MY3jR anumatiTransactionDaoProvider;
    private final MY3jR cryptographyRepoProvider;

    public CryptographyViewModel_Factory(MY3jR mY3jR, MY3jR mY3jR2) {
        this.cryptographyRepoProvider = mY3jR;
        this.anumatiTransactionDaoProvider = mY3jR2;
    }

    public static CryptographyViewModel_Factory create(MY3jR mY3jR, MY3jR mY3jR2) {
        return new CryptographyViewModel_Factory(mY3jR, mY3jR2);
    }

    public static CryptographyViewModel newInstance(CryptographyRepo cryptographyRepo, AnumatiTransactionsDao anumatiTransactionsDao) {
        return new CryptographyViewModel(cryptographyRepo, anumatiTransactionsDao);
    }

    @Override // p134eb.MY3jR
    public CryptographyViewModel get() {
        return newInstance((CryptographyRepo) this.cryptographyRepoProvider.get(), (AnumatiTransactionsDao) this.anumatiTransactionDaoProvider.get());
    }
}
