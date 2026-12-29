package com.savvi.rangedatepicker;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class CalendarPickerView extends ListView {
    private int A;
    private int B;
    private boolean C;
    private int D;
    private Typeface E;
    private Typeface F;
    private j G;
    private e H;
    private k I;
    private c J;
    private List<com.savvi.rangedatepicker.a> K;
    private com.savvi.rangedatepicker.b L;
    private boolean M;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f11296f;
    private final com.savvi.rangedatepicker.d<String, List<List<com.savvi.rangedatepicker.f>>> g;
    final MonthView.a h;
    final List<com.savvi.rangedatepicker.g> i;
    final List<com.savvi.rangedatepicker.f> j;
    final List<com.savvi.rangedatepicker.f> k;
    final List<Calendar> l;
    final List<Calendar> m;
    ArrayList<Integer> n;
    private Locale o;
    private TimeZone p;
    private DateFormat q;
    private DateFormat r;
    private Calendar s;
    private Calendar t;
    private Calendar u;
    private boolean v;
    l w;
    Calendar x;
    private int y;
    private int z;

    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f11297f;
        final /* synthetic */ boolean g;

        a(int i, boolean z) {
            this.f11297f = i;
            this.g = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.savvi.rangedatepicker.e.b("Scrolling to position %d", Integer.valueOf(this.f11297f));
            if (this.g) {
                CalendarPickerView.this.smoothScrollToPosition(this.f11297f);
            } else {
                CalendarPickerView.this.setSelection(this.f11297f);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11298a;

        static {
            int[] iArr = new int[l.values().length];
            f11298a = iArr;
            try {
                iArr[l.RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11298a[l.MULTIPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11298a[l.SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface c {
        boolean a(Date date);
    }

    private class d implements MonthView.a {
        private d() {
        }

        @Override // com.savvi.rangedatepicker.MonthView.a
        public void a(com.savvi.rangedatepicker.f fVar) {
            Date dateA = fVar.a();
            if (CalendarPickerView.this.k.contains(fVar)) {
                return;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dateA);
            if (CalendarPickerView.this.n.contains(Integer.valueOf(calendar.get(7)))) {
                return;
            }
            if (CalendarPickerView.this.J == null || !CalendarPickerView.this.J.a(dateA)) {
                if (!CalendarPickerView.A(dateA, CalendarPickerView.this.s, CalendarPickerView.this.t) || !CalendarPickerView.this.J(dateA)) {
                    if (CalendarPickerView.this.I != null) {
                        CalendarPickerView.this.I.a(dateA);
                        return;
                    }
                    return;
                }
                boolean zE = CalendarPickerView.this.E(dateA, fVar);
                if (CalendarPickerView.this.G != null) {
                    if (zE) {
                        CalendarPickerView.this.G.a(dateA);
                    } else {
                        CalendarPickerView.this.G.b(dateA);
                    }
                }
            }
        }

        /* synthetic */ d(CalendarPickerView calendarPickerView, a aVar) {
            this();
        }
    }

    public interface e {
        boolean a(Date date);
    }

    private class f implements k {
        private f(CalendarPickerView calendarPickerView) {
        }

        @Override // com.savvi.rangedatepicker.CalendarPickerView.k
        public void a(Date date) {
        }

        /* synthetic */ f(CalendarPickerView calendarPickerView, a aVar) {
            this(calendarPickerView);
        }
    }

    public class g {
        public g() {
        }

        public g a(l lVar) {
            CalendarPickerView calendarPickerView = CalendarPickerView.this;
            calendarPickerView.w = lVar;
            calendarPickerView.V();
            return this;
        }

        public g b(Date date) {
            c(Collections.singletonList(date));
            return this;
        }

        public g c(Collection<Date> collection) {
            if (CalendarPickerView.this.w == l.SINGLE && collection.size() > 1) {
                throw new IllegalArgumentException("SINGLE mode can't be used with multiple selectedDates");
            }
            if (CalendarPickerView.this.w == l.RANGE && collection.size() > 2) {
                throw new IllegalArgumentException("RANGE mode only allows two selectedDates.  You tried to pass " + collection.size());
            }
            if (collection != null) {
                Iterator<Date> it = collection.iterator();
                while (it.hasNext()) {
                    CalendarPickerView.this.T(it.next());
                }
            }
            CalendarPickerView.this.Q();
            CalendarPickerView.this.V();
            return this;
        }
    }

    private class h extends BaseAdapter {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final LayoutInflater f11301f;

        /* synthetic */ h(CalendarPickerView calendarPickerView, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return CalendarPickerView.this.i.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return CalendarPickerView.this.i.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            MonthView monthViewA = (MonthView) view;
            if (monthViewA == null || !monthViewA.getTag(com.savvi.rangedatepicker.k.f11330b).equals(CalendarPickerView.this.L.getClass())) {
                LayoutInflater layoutInflater = this.f11301f;
                DateFormat dateFormat = CalendarPickerView.this.q;
                CalendarPickerView calendarPickerView = CalendarPickerView.this;
                monthViewA = MonthView.a(viewGroup, layoutInflater, dateFormat, calendarPickerView.h, calendarPickerView.x, calendarPickerView.y, CalendarPickerView.this.z, CalendarPickerView.this.A, CalendarPickerView.this.B, CalendarPickerView.this.C, CalendarPickerView.this.D, CalendarPickerView.this.K, CalendarPickerView.this.o, CalendarPickerView.this.L);
                monthViewA.setTag(com.savvi.rangedatepicker.k.f11330b, CalendarPickerView.this.L.getClass());
            } else {
                monthViewA.setDecorators(CalendarPickerView.this.K);
            }
            int size = CalendarPickerView.this.M ? (CalendarPickerView.this.i.size() - i) - 1 : i;
            monthViewA.c(CalendarPickerView.this.i.get(size), (List) CalendarPickerView.this.g.c(size), CalendarPickerView.this.v, CalendarPickerView.this.E, CalendarPickerView.this.F, CalendarPickerView.this.n);
            return monthViewA;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return false;
        }

        private h() {
            this.f11301f = LayoutInflater.from(CalendarPickerView.this.getContext());
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.savvi.rangedatepicker.f f11302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11303b;

        public i(com.savvi.rangedatepicker.f fVar, int i) {
            this.f11302a = fVar;
            this.f11303b = i;
        }
    }

    public interface j {
        void a(Date date);

        void b(Date date);
    }

    public interface k {
        void a(Date date);
    }

    public enum l {
        SINGLE,
        MULTIPLE,
        RANGE
    }

    public CalendarPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new com.savvi.rangedatepicker.d<>();
        a aVar = null;
        this.h = new d(this, aVar);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList<>();
        this.I = new f(this, aVar);
        this.L = new com.savvi.rangedatepicker.c();
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.f11334a);
        int color = typedArrayObtainStyledAttributes.getColor(n.f11335b, resources.getColor(com.savvi.rangedatepicker.i.f11323a));
        this.y = typedArrayObtainStyledAttributes.getColor(n.f11339f, resources.getColor(com.savvi.rangedatepicker.i.f11324b));
        this.z = typedArrayObtainStyledAttributes.getResourceId(n.f11336c, com.savvi.rangedatepicker.j.f11327a);
        this.A = typedArrayObtainStyledAttributes.getResourceId(n.f11337d, com.savvi.rangedatepicker.j.f11328b);
        this.B = typedArrayObtainStyledAttributes.getColor(n.h, resources.getColor(com.savvi.rangedatepicker.i.f11326d));
        this.C = typedArrayObtainStyledAttributes.getBoolean(n.f11338e, true);
        this.D = typedArrayObtainStyledAttributes.getColor(n.g, resources.getColor(com.savvi.rangedatepicker.i.f11325c));
        typedArrayObtainStyledAttributes.recycle();
        this.f11296f = new h(this, aVar);
        setDivider(null);
        setDividerHeight(0);
        setBackgroundColor(color);
        setCacheColorHint(color);
        this.p = TimeZone.getDefault();
        this.o = Locale.getDefault();
        if (isInEditMode()) {
            Calendar calendar = Calendar.getInstance(this.p, this.o);
            calendar.add(1, 1);
            H(new Date(), calendar.getTime()).b(new Date());
        }
    }

    static boolean A(Date date, Calendar calendar, Calendar calendar2) {
        Date time = calendar.getTime();
        return (date.equals(time) || date.after(time)) && date.before(calendar2.getTime());
    }

    private void B() {
        for (com.savvi.rangedatepicker.f fVar : this.j) {
            fVar.l(false);
            if (this.k.contains(fVar)) {
                fVar.m(false);
                fVar.j(true);
            }
            if (this.G != null) {
                Date dateA = fVar.a();
                if (this.w == l.RANGE) {
                    int iIndexOf = this.j.indexOf(fVar);
                    if (iIndexOf == 0 || iIndexOf == this.j.size() - 1) {
                        this.G.b(dateA);
                    }
                } else {
                    this.G.b(dateA);
                }
            }
        }
        this.j.clear();
        this.l.clear();
    }

    private static boolean C(List<Calendar> list, Calendar calendar) {
        Iterator<Calendar> it = list.iterator();
        while (it.hasNext()) {
            if (O(calendar, it.next())) {
                return true;
            }
        }
        return false;
    }

    private static String D(Date date, Date date2) {
        return "minDate: " + date + "\nmaxDate: " + date2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(Date date, com.savvi.rangedatepicker.f fVar) {
        Calendar calendar = Calendar.getInstance(this.p, this.o);
        calendar.setTime(date);
        setMidnight(calendar);
        Iterator<com.savvi.rangedatepicker.f> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().k(o.NONE);
        }
        int i2 = b.f11298a[this.w.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                date = y(date, calendar);
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("Unknown selectionMode " + this.w);
                }
                B();
            }
        } else if (this.l.size() > 1) {
            B();
        } else if (this.l.size() == 1 && calendar.before(this.l.get(0))) {
            B();
        }
        if (date != null) {
            if (this.j.size() == 0 || !this.j.get(0).equals(fVar)) {
                this.j.add(fVar);
                fVar.l(true);
            }
            this.l.add(calendar);
            if (this.w == l.RANGE && this.j.size() > 1) {
                Date dateA = this.j.get(0).a();
                Date dateA2 = this.j.get(1).a();
                this.j.get(0).k(o.FIRST);
                this.j.get(1).k(o.LAST);
                int iA = this.g.a(N(this.l.get(1)));
                for (int iA2 = this.g.a(N(this.l.get(0))); iA2 <= iA; iA2++) {
                    Iterator<List<com.savvi.rangedatepicker.f>> it2 = this.g.c(iA2).iterator();
                    while (it2.hasNext()) {
                        for (com.savvi.rangedatepicker.f fVar2 : it2.next()) {
                            if (fVar2.a().after(dateA) && fVar2.a().before(dateA2) && fVar2.f()) {
                                if (this.k.contains(fVar2)) {
                                    fVar2.l(false);
                                    fVar2.m(true);
                                    fVar2.j(false);
                                    this.j.add(fVar2);
                                } else if (!this.n.contains(Integer.valueOf(fVar2.a().getDay() + 1))) {
                                    fVar2.l(true);
                                    fVar2.k(o.MIDDLE);
                                    this.j.add(fVar2);
                                }
                            }
                        }
                    }
                }
            }
        }
        V();
        return date != null;
    }

    private i F(Date date) {
        Calendar calendar = Calendar.getInstance(this.p, this.o);
        calendar.setTime(date);
        String strN = N(calendar);
        Calendar calendar2 = Calendar.getInstance(this.p, this.o);
        int iA = this.g.a(strN);
        Iterator<List<com.savvi.rangedatepicker.f>> it = this.g.get(strN).iterator();
        while (it.hasNext()) {
            for (com.savvi.rangedatepicker.f fVar : it.next()) {
                calendar2.setTime(fVar.a());
                if (O(calendar2, calendar) && fVar.f()) {
                    return new i(fVar, iA);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J(Date date) {
        e eVar = this.H;
        return eVar == null || eVar.a(date);
    }

    private static Calendar K(List<Calendar> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list);
        return list.get(list.size() - 1);
    }

    private static Calendar L(List<Calendar> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list);
        return list.get(0);
    }

    private String M(com.savvi.rangedatepicker.g gVar) {
        return gVar.c() + "-" + gVar.b();
    }

    private String N(Calendar calendar) {
        return calendar.get(1) + "-" + calendar.get(2);
    }

    private static boolean O(Calendar calendar, Calendar calendar2) {
        return calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1) && calendar.get(5) == calendar2.get(5);
    }

    private static boolean P(Calendar calendar, com.savvi.rangedatepicker.g gVar) {
        return calendar.get(2) == gVar.b() && calendar.get(1) == gVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        Calendar calendar = Calendar.getInstance(this.p, this.o);
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            com.savvi.rangedatepicker.g gVar = this.i.get(i2);
            if (numValueOf == null) {
                Iterator<Calendar> it = this.l.iterator();
                while (it.hasNext()) {
                    if (P(it.next(), gVar)) {
                        numValueOf = Integer.valueOf(i2);
                        break;
                    }
                }
                if (numValueOf == null && numValueOf2 == null && P(calendar, gVar)) {
                    numValueOf2 = Integer.valueOf(i2);
                }
            }
        }
        if (numValueOf != null) {
            R(numValueOf.intValue());
        } else if (numValueOf2 != null) {
            R(numValueOf2.intValue());
        }
    }

    private void R(int i2) {
        S(i2, false);
    }

    private void S(int i2, boolean z) {
        post(new a(i2, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        if (getAdapter() == null) {
            setAdapter((ListAdapter) this.f11296f);
        }
        this.f11296f.notifyDataSetChanged();
    }

    private void W(Date date) {
        if (date == null) {
            throw new IllegalArgumentException("Selected date must be non-null.");
        }
        if (date.before(this.s.getTime()) || date.after(this.t.getTime())) {
            throw new IllegalArgumentException(String.format("SelectedDate must be between minDate and maxDate.%nminDate: %s%nmaxDate: %s%nselectedDate: %s", this.s.getTime(), this.t.getTime(), date));
        }
    }

    static void setMidnight(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    private Date y(Date date, Calendar calendar) {
        for (com.savvi.rangedatepicker.f fVar : this.j) {
            if (fVar.a().equals(date)) {
                fVar.l(false);
                this.j.remove(fVar);
                date = null;
                break;
            }
        }
        for (Calendar calendar2 : this.l) {
            if (O(calendar2, calendar)) {
                this.l.remove(calendar2);
                break;
            }
        }
        return date;
    }

    private static boolean z(Calendar calendar, Calendar calendar2, Calendar calendar3) {
        return A(calendar.getTime(), calendar2, calendar3);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    List<List<com.savvi.rangedatepicker.f>> G(com.savvi.rangedatepicker.g gVar, Calendar calendar) {
        o oVar;
        o oVar2;
        Calendar calendar2 = Calendar.getInstance(this.p, this.o);
        calendar2.setTime(calendar.getTime());
        ArrayList arrayList = new ArrayList();
        calendar2.set(5, 1);
        int i2 = 7;
        int firstDayOfWeek = calendar2.getFirstDayOfWeek() - calendar2.get(7);
        if (firstDayOfWeek > 0) {
            firstDayOfWeek -= 7;
        }
        calendar2.add(5, firstDayOfWeek);
        Calendar calendarL = L(this.l);
        Calendar calendarK = K(this.l);
        while (true) {
            if ((calendar2.get(2) >= gVar.b() + 1 && calendar2.get(1) >= gVar.c()) || calendar2.get(1) > gVar.c()) {
                break;
            }
            com.savvi.rangedatepicker.e.b("Building week row starting at %s", calendar2.getTime());
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(arrayList2);
            int i3 = 0;
            while (i3 < i2) {
                Date time = calendar2.getTime();
                boolean z = calendar2.get(2) == gVar.b();
                boolean z2 = z && C(this.l, calendar2);
                boolean z3 = z && z(calendar2, this.s, this.t) && J(time);
                boolean zO = O(calendar2, this.x);
                boolean zC = C(this.m, calendar2);
                int i4 = calendar2.get(5);
                o oVar3 = o.NONE;
                if (this.l.size() <= 1) {
                    oVar = oVar3;
                } else {
                    if (O(calendarL, calendar2)) {
                        oVar2 = o.FIRST;
                    } else if (O(K(this.l), calendar2)) {
                        oVar2 = o.LAST;
                    } else if (z(calendar2, calendarL, calendarK)) {
                        oVar2 = o.MIDDLE;
                    } else {
                        oVar = oVar3;
                    }
                    oVar = oVar2;
                }
                arrayList2.add(new com.savvi.rangedatepicker.f(time, z, z3, z2, zO, zC, i4, oVar));
                calendar2.add(5, 1);
                i3++;
                i2 = 7;
            }
        }
        return arrayList;
    }

    public g H(Date date, Date date2) {
        return I(date, date2, TimeZone.getDefault(), Locale.getDefault(), new SimpleDateFormat("MMMM", Locale.getDefault()));
    }

    @TargetApi(9)
    public g I(Date date, Date date2, TimeZone timeZone, Locale locale, DateFormat dateFormat) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("minDate and maxDate must be non-null.  " + D(date, date2));
        }
        if (date.after(date2)) {
            throw new IllegalArgumentException("minDate must be before maxDate.  " + D(date, date2));
        }
        if (locale == null) {
            throw new IllegalArgumentException("Locale is null.");
        }
        if (timeZone == null) {
            throw new IllegalArgumentException("Time zone is null.");
        }
        this.p = timeZone;
        this.o = locale;
        this.x = Calendar.getInstance(timeZone, locale);
        this.s = Calendar.getInstance(timeZone, locale);
        this.t = Calendar.getInstance(timeZone, locale);
        this.u = Calendar.getInstance(timeZone, locale);
        dateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E", locale);
        this.q = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        DateFormat dateInstance = DateFormat.getDateInstance(2, locale);
        this.r = dateInstance;
        dateInstance.setTimeZone(timeZone);
        this.w = l.SINGLE;
        this.l.clear();
        this.j.clear();
        this.m.clear();
        this.k.clear();
        this.g.clear();
        this.i.clear();
        this.s.setTime(date);
        this.t.setTime(date2);
        setMidnight(this.s);
        setMidnight(this.t);
        this.v = false;
        this.t.add(12, -1);
        this.u.setTime(this.s.getTime());
        int i2 = this.t.get(2);
        int i3 = this.t.get(1);
        while (true) {
            if ((this.u.get(2) > i2 && this.u.get(1) >= i3) || this.u.get(1) >= i3 + 1) {
                break;
            }
            Date time = this.u.getTime();
            com.savvi.rangedatepicker.g gVar = new com.savvi.rangedatepicker.g(this.u.get(2), this.u.get(1), time, dateFormat.format(time));
            this.g.put(M(gVar), G(gVar, this.u));
            com.savvi.rangedatepicker.e.b("Adding month %s", gVar);
            this.i.add(gVar);
            this.u.add(2, 1);
        }
        V();
        return new g();
    }

    public boolean T(Date date) {
        return U(date, false);
    }

    public boolean U(Date date, boolean z) {
        W(date);
        i iVarF = F(date);
        if (iVarF == null || !J(date)) {
            return false;
        }
        boolean zE = E(date, iVarF.f11302a);
        if (zE) {
            S(iVarF.f11303b, z);
        }
        return zE;
    }

    public List<com.savvi.rangedatepicker.a> getDecorators() {
        return this.K;
    }

    public Date getSelectedDate() {
        if (this.l.size() > 0) {
            return this.l.get(0).getTime();
        }
        return null;
    }

    public List<Date> getSelectedDates() {
        ArrayList arrayList = new ArrayList();
        for (com.savvi.rangedatepicker.f fVar : this.j) {
            if (!this.k.contains(fVar)) {
                arrayList.add(fVar.a());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.i.isEmpty()) {
            throw new IllegalStateException("Must have at least one month to display.  Did you forget to call init()?");
        }
        super.onMeasure(i2, i3);
    }

    public void setCellClickInterceptor(c cVar) {
        this.J = cVar;
    }

    public void setCustomDayView(com.savvi.rangedatepicker.b bVar) {
        this.L = bVar;
        h hVar = this.f11296f;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    public void setDateSelectableFilter(e eVar) {
        this.H = eVar;
    }

    public void setDateTypeface(Typeface typeface) {
        this.F = typeface;
        V();
    }

    public void setDecorators(List<com.savvi.rangedatepicker.a> list) {
        this.K = list;
        h hVar = this.f11296f;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    public void setOnDateSelectedListener(j jVar) {
        this.G = jVar;
    }

    public void setOnInvalidDateSelectedListener(k kVar) {
        this.I = kVar;
    }

    public void setTitleTypeface(Typeface typeface) {
        this.E = typeface;
        V();
    }

    public void setTypeface(Typeface typeface) {
        setTitleTypeface(typeface);
        setDateTypeface(typeface);
    }
}
