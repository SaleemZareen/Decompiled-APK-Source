package com.jbs.hk.c.helper;

import android.text.InputFilter;
import android.text.Spanned;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: InputFilterEditText.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11047d;

    public g(int i, int i2, boolean z, String str) {
        this.f11046c = BuildConfig.FLAVOR;
        this.f11044a = i;
        this.f11045b = i2;
        this.f11047d = z;
        this.f11046c = str;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (!this.f11047d && charSequence != null) {
            if (this.f11046c.contains(BuildConfig.FLAVOR + ((Object) charSequence))) {
                return BuildConfig.FLAVOR;
            }
        }
        int length = spanned.length();
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (spanned.charAt(i5) == '.') {
                break;
            }
            i5++;
        }
        if (i5 >= 0) {
            if (charSequence.toString().equals(".")) {
                return BuildConfig.FLAVOR;
            }
            if ((i4 <= i5 && charSequence.length() >= this.f11045b) || length - i5 > this.f11044a) {
                return BuildConfig.FLAVOR;
            }
        }
        int length2 = this.f11045b - (spanned.length() - (i4 - i3));
        if (length2 <= 0) {
            return BuildConfig.FLAVOR;
        }
        if (length2 >= i2 - i) {
            return null;
        }
        int i6 = length2 + i;
        return (Character.isHighSurrogate(charSequence.charAt(i6 + (-1))) && (i6 = i6 + (-1)) == i) ? BuildConfig.FLAVOR : charSequence.subSequence(i, i6);
    }
}
