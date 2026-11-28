package com.paytm.android.chat.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH extends androidx.recyclerview.widget.JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(p217h2.Gyx10a oldItem, p217h2.Gyx10a newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof h2.Gyx10a.RFQ3AA8) && (newItem instanceof h2.Gyx10a.RFQ3AA8)) {
            return Intrinsics.areEqual(((h2.Gyx10a.RFQ3AA8) oldItem).eszJ2B0a().zDWsfFRp(), ((h2.Gyx10a.RFQ3AA8) newItem).eszJ2B0a().zDWsfFRp());
        }
        if ((oldItem instanceof h2.Gyx10a.AAnYcst) && (newItem instanceof h2.Gyx10a.AAnYcst)) {
            return ((h2.Gyx10a.AAnYcst) oldItem).eszJ2B0a() == ((h2.Gyx10a.AAnYcst) newItem).eszJ2B0a();
        }
        if ((oldItem instanceof h2.Gyx10a.N1vNRFSd) && (newItem instanceof h2.Gyx10a.N1vNRFSd)) {
            return ((h2.Gyx10a.N1vNRFSd) oldItem).eszJ2B0a() == ((h2.Gyx10a.N1vNRFSd) newItem).eszJ2B0a();
        }
        if ((oldItem instanceof h2.Gyx10a.MY3jR) && (newItem instanceof h2.Gyx10a.MY3jR)) {
            return ((h2.Gyx10a.MY3jR) oldItem).eszJ2B0a() == ((h2.Gyx10a.MY3jR) newItem).eszJ2B0a();
        }
        if ((oldItem instanceof h2.Gyx10a.LNd998w) && (newItem instanceof h2.Gyx10a.LNd998w)) {
            return Intrinsics.areEqual(((h2.Gyx10a.LNd998w) oldItem).eszJ2B0a(), ((h2.Gyx10a.LNd998w) newItem).eszJ2B0a());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(p217h2.Gyx10a oldItem, p217h2.Gyx10a newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof h2.Gyx10a.RFQ3AA8) && (newItem instanceof h2.Gyx10a.RFQ3AA8)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof h2.Gyx10a.MY3jR) && (newItem instanceof h2.Gyx10a.MY3jR)) {
            return Intrinsics.areEqual(((h2.Gyx10a.MY3jR) oldItem).aXYSYCVY(), ((h2.Gyx10a.MY3jR) newItem).aXYSYCVY());
        }
        if ((oldItem instanceof h2.Gyx10a.LNd998w) && (newItem instanceof h2.Gyx10a.LNd998w)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof h2.Gyx10a.N1vNRFSd) && (newItem instanceof h2.Gyx10a.N1vNRFSd)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof h2.Gyx10a.AAnYcst) && (newItem instanceof h2.Gyx10a.AAnYcst)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        return false;
    }
}
