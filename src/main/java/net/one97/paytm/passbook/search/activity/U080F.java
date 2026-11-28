package net.one97.paytm.passbook.search.activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class U080F {
    public static void aXYSYCVY(SearchTransactionHistory searchTransactionHistory, Bh.MY3jR mY3jR) {
        searchTransactionHistory.rolloutManager = mY3jR;
    }

    public static void eLbhX59K(SearchTransactionHistory searchTransactionHistory, net.one97.paytm.passbook.uthlisting.data.repo.Bv3FS bv3FS) {
        searchTransactionHistory.uthMetadataRepository = bv3FS;
    }

    public static void eszJ2B0a(SearchTransactionHistory searchTransactionHistory, net.one97.paytm.passbook.uthlisting.data.repo.MY3jR mY3jR) {
        searchTransactionHistory.historyRepository = mY3jR;
    }
}
