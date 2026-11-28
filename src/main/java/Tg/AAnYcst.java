package Tg;

import Qg.BudgetApiResponse;
import Qg.BudgetPayload;
import Qg.CategoryBudgetItem;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p597th.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a(p597th.AAnYcst aAnYcst, String noBudgetCodesCsv) {
        Double monthlyBudgetAmount;
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(noBudgetCodesCsv, "noBudgetCodesCsv");
        BudgetApiResponse budgetApiResponse = (BudgetApiResponse) aAnYcst.eszJ2B0a();
        if (budgetApiResponse == null) {
            p597th.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
            budgetApiResponse = mY3jRAXYSYCVY != null ? (BudgetApiResponse) mY3jRAXYSYCVY.eszJ2B0a() : null;
        }
        BudgetPayload response = budgetApiResponse != null ? budgetApiResponse.getResponse() : null;
        double dDoubleValue = 0.0d;
        if (Sg.MY3jR.eszJ2B0a.eszJ2B0a(budgetApiResponse != null ? budgetApiResponse.getResponseCode() : null, noBudgetCodesCsv)) {
            return new MY3jR(true, 0.0d, CollectionsKt.emptyList());
        }
        if (aAnYcst.eLbhX59K() != XbU7b.SUCCESS) {
            return MY3jR.zDWsfFRp.eszJ2B0a();
        }
        if (response != null && (monthlyBudgetAmount = response.getMonthlyBudgetAmount()) != null) {
            dDoubleValue = monthlyBudgetAmount.doubleValue();
        }
        List<CategoryBudgetItem> categoryBudget = response != null ? response.getCategoryBudget() : null;
        if (categoryBudget == null) {
            categoryBudget = CollectionsKt.emptyList();
        }
        return new MY3jR(true, dDoubleValue, categoryBudget);
    }
}
