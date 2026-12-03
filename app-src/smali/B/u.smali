.class public final LB/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/j;
.implements LP/m;
.implements LL/e0;
.implements LT/q;
.implements LL/a0;


# static fields
.field public static final h0:Ljava/util/Set;


# instance fields
.field public final A:Landroid/os/Handler;

.field public final B:Ljava/util/ArrayList;

.field public final C:Ljava/util/Map;

.field public D:LM/f;

.field public E:[LB/t;

.field public F:[I

.field public final G:Ljava/util/HashSet;

.field public final H:Landroid/util/SparseIntArray;

.field public I:LB/s;

.field public J:I

.field public K:I

.field public L:Z

.field public M:Z

.field public N:I

.field public O:Lo/n;

.field public P:Lo/n;

.field public Q:Z

.field public R:LL/k0;

.field public S:Ljava/util/Set;

.field public T:[I

.field public U:I

.field public V:Z

.field public W:[Z

.field public X:[Z

.field public Y:J

.field public Z:J

.field public a0:Z

.field public b0:Z

.field public c0:Z

.field public d0:Z

.field public e0:J

.field public f0:Lo/k;

.field public g0:LB/l;

.field public final j:Ljava/lang/String;

.field public final k:I

.field public final l:LA/c;

.field public final m:LB/j;

.field public final n:LP/e;

.field public final o:Lo/n;

.field public final p:LA/j;

.field public final q:LA/f;

.field public final r:LB/k;

.field public final s:LP/p;

.field public final t:LA/f;

.field public final u:I

.field public final v:LB/f;

.field public final w:Ljava/util/ArrayList;

.field public final x:Ljava/util/List;

.field public final y:LB/q;

.field public final z:LB/q;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x5

    .line 14
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    filled-new-array {v1, v2, v3}, [Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, LB/u;->h0:Ljava/util/Set;

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILA/c;LB/j;Ljava/util/Map;LP/e;JLo/n;LA/j;LA/f;LB/k;LA/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB/u;->j:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, LB/u;->k:I

    .line 7
    .line 8
    iput-object p3, p0, LB/u;->l:LA/c;

    .line 9
    .line 10
    iput-object p4, p0, LB/u;->m:LB/j;

    .line 11
    .line 12
    iput-object p5, p0, LB/u;->C:Ljava/util/Map;

    .line 13
    .line 14
    iput-object p6, p0, LB/u;->n:LP/e;

    .line 15
    .line 16
    iput-object p9, p0, LB/u;->o:Lo/n;

    .line 17
    .line 18
    iput-object p10, p0, LB/u;->p:LA/j;

    .line 19
    .line 20
    iput-object p11, p0, LB/u;->q:LA/f;

    .line 21
    .line 22
    iput-object p12, p0, LB/u;->r:LB/k;

    .line 23
    .line 24
    iput-object p13, p0, LB/u;->t:LA/f;

    .line 25
    .line 26
    iput p14, p0, LB/u;->u:I

    .line 27
    .line 28
    new-instance p1, LP/p;

    .line 29
    .line 30
    const-string p2, "Loader:HlsSampleStreamWrapper"

    .line 31
    .line 32
    invoke-direct {p1, p2}, LP/p;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LB/u;->s:LP/p;

    .line 36
    .line 37
    new-instance p1, LB/f;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    iput-object p2, p1, LB/f;->b:Ljava/lang/Object;

    .line 44
    .line 45
    const/4 p3, 0x0

    .line 46
    iput-boolean p3, p1, LB/f;->a:Z

    .line 47
    .line 48
    iput-object p2, p1, LB/f;->c:Ljava/lang/Object;

    .line 49
    .line 50
    iput-object p1, p0, LB/u;->v:LB/f;

    .line 51
    .line 52
    new-array p1, p3, [I

    .line 53
    .line 54
    iput-object p1, p0, LB/u;->F:[I

    .line 55
    .line 56
    new-instance p1, Ljava/util/HashSet;

    .line 57
    .line 58
    sget-object p4, LB/u;->h0:Ljava/util/Set;

    .line 59
    .line 60
    invoke-interface {p4}, Ljava/util/Set;->size()I

    .line 61
    .line 62
    .line 63
    move-result p5

    .line 64
    invoke-direct {p1, p5}, Ljava/util/HashSet;-><init>(I)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, LB/u;->G:Ljava/util/HashSet;

    .line 68
    .line 69
    new-instance p1, Landroid/util/SparseIntArray;

    .line 70
    .line 71
    invoke-interface {p4}, Ljava/util/Set;->size()I

    .line 72
    .line 73
    .line 74
    move-result p4

    .line 75
    invoke-direct {p1, p4}, Landroid/util/SparseIntArray;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, LB/u;->H:Landroid/util/SparseIntArray;

    .line 79
    .line 80
    new-array p1, p3, [LB/t;

    .line 81
    .line 82
    iput-object p1, p0, LB/u;->E:[LB/t;

    .line 83
    .line 84
    new-array p1, p3, [Z

    .line 85
    .line 86
    iput-object p1, p0, LB/u;->X:[Z

    .line 87
    .line 88
    new-array p1, p3, [Z

    .line 89
    .line 90
    iput-object p1, p0, LB/u;->W:[Z

    .line 91
    .line 92
    new-instance p1, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object p1, p0, LB/u;->w:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, LB/u;->x:Ljava/util/List;

    .line 104
    .line 105
    new-instance p1, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object p1, p0, LB/u;->B:Ljava/util/ArrayList;

    .line 111
    .line 112
    new-instance p1, LB/q;

    .line 113
    .line 114
    invoke-direct {p1, p0, p3}, LB/q;-><init>(LB/u;I)V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, LB/u;->y:LB/q;

    .line 118
    .line 119
    new-instance p1, LB/q;

    .line 120
    .line 121
    const/4 p3, 0x1

    .line 122
    invoke-direct {p1, p0, p3}, LB/q;-><init>(LB/u;I)V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, LB/u;->z:LB/q;

    .line 126
    .line 127
    invoke-static {p2}, Lr/w;->m(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object p1, p0, LB/u;->A:Landroid/os/Handler;

    .line 132
    .line 133
    iput-wide p7, p0, LB/u;->Y:J

    .line 134
    .line 135
    iput-wide p7, p0, LB/u;->Z:J

    .line 136
    .line 137
    return-void
.end method

.method public static A(I)I
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v1, :cond_2

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    if-eq p0, v0, :cond_1

    .line 7
    .line 8
    if-eq p0, v2, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    return v1

    .line 13
    :cond_1
    return v2

    .line 14
    :cond_2
    return v0
.end method

.method public static j(II)LT/n;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Unmapped track with id "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, " of type "

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string p1, "HlsSampleStreamWrapper"

    .line 24
    .line 25
    invoke-static {p1, p0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance p0, LT/n;

    .line 29
    .line 30
    invoke-direct {p0}, LT/n;-><init>()V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public static x(Lo/n;Lo/n;Z)Lo/n;
    .locals 7

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    iget-object v0, p0, Lo/n;->k:Ljava/lang/String;

    .line 5
    .line 6
    iget-object v1, p1, Lo/n;->n:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v1}, Lo/C;->h(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-static {v0, v2}, Lr/w;->s(Ljava/lang/String;I)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    invoke-static {v0, v2}, Lr/w;->t(Ljava/lang/String;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lo/C;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {v0, v1}, Lo/C;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-virtual {p1}, Lo/n;->a()Lo/m;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object v5, p0, Lo/n;->a:Ljava/lang/String;

    .line 37
    .line 38
    iput-object v5, v3, Lo/m;->a:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v5, p0, Lo/n;->b:Ljava/lang/String;

    .line 41
    .line 42
    iput-object v5, v3, Lo/m;->b:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v5, p0, Lo/n;->c:LS0/I;

    .line 45
    .line 46
    invoke-static {v5}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    iput-object v5, v3, Lo/m;->c:LS0/I;

    .line 51
    .line 52
    iget-object v5, p0, Lo/n;->d:Ljava/lang/String;

    .line 53
    .line 54
    iput-object v5, v3, Lo/m;->d:Ljava/lang/String;

    .line 55
    .line 56
    iget v5, p0, Lo/n;->e:I

    .line 57
    .line 58
    iput v5, v3, Lo/m;->e:I

    .line 59
    .line 60
    iget v5, p0, Lo/n;->f:I

    .line 61
    .line 62
    iput v5, v3, Lo/m;->f:I

    .line 63
    .line 64
    const/4 v5, -0x1

    .line 65
    if-eqz p2, :cond_2

    .line 66
    .line 67
    iget v6, p0, Lo/n;->h:I

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move v6, v5

    .line 71
    :goto_1
    iput v6, v3, Lo/m;->h:I

    .line 72
    .line 73
    if-eqz p2, :cond_3

    .line 74
    .line 75
    iget p2, p0, Lo/n;->i:I

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move p2, v5

    .line 79
    :goto_2
    iput p2, v3, Lo/m;->i:I

    .line 80
    .line 81
    iput-object v0, v3, Lo/m;->j:Ljava/lang/String;

    .line 82
    .line 83
    const/4 p2, 0x2

    .line 84
    if-ne v2, p2, :cond_4

    .line 85
    .line 86
    iget p2, p0, Lo/n;->u:I

    .line 87
    .line 88
    iput p2, v3, Lo/m;->t:I

    .line 89
    .line 90
    iget p2, p0, Lo/n;->v:I

    .line 91
    .line 92
    iput p2, v3, Lo/m;->u:I

    .line 93
    .line 94
    iget p2, p0, Lo/n;->w:F

    .line 95
    .line 96
    iput p2, v3, Lo/m;->v:F

    .line 97
    .line 98
    :cond_4
    if-eqz v1, :cond_5

    .line 99
    .line 100
    invoke-static {v1}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    iput-object p2, v3, Lo/m;->m:Ljava/lang/String;

    .line 105
    .line 106
    :cond_5
    iget p2, p0, Lo/n;->C:I

    .line 107
    .line 108
    if-eq p2, v5, :cond_6

    .line 109
    .line 110
    if-ne v2, v4, :cond_6

    .line 111
    .line 112
    iput p2, v3, Lo/m;->B:I

    .line 113
    .line 114
    :cond_6
    iget-object p0, p0, Lo/n;->l:Lo/B;

    .line 115
    .line 116
    if-eqz p0, :cond_8

    .line 117
    .line 118
    iget-object p1, p1, Lo/n;->l:Lo/B;

    .line 119
    .line 120
    if-eqz p1, :cond_7

    .line 121
    .line 122
    invoke-virtual {p1, p0}, Lo/B;->e(Lo/B;)Lo/B;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    :cond_7
    iput-object p0, v3, Lo/m;->k:Lo/B;

    .line 127
    .line 128
    :cond_8
    new-instance p0, Lo/n;

    .line 129
    .line 130
    invoke-direct {p0, v3}, Lo/n;-><init>(Lo/m;)V

    .line 131
    .line 132
    .line 133
    return-object p0
.end method


# virtual methods
.method public final B()Z
    .locals 4

    .line 1
    iget-wide v0, p0, LB/u;->Z:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public final C()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LB/u;->Q:Z

    .line 4
    .line 5
    if-nez v1, :cond_1a

    .line 6
    .line 7
    iget-object v1, v0, LB/u;->T:[I

    .line 8
    .line 9
    if-nez v1, :cond_1a

    .line 10
    .line 11
    iget-boolean v1, v0, LB/u;->L:Z

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_12

    .line 16
    .line 17
    :cond_0
    iget-object v1, v0, LB/u;->E:[LB/t;

    .line 18
    .line 19
    array-length v2, v1

    .line 20
    const/4 v3, 0x0

    .line 21
    move v4, v3

    .line 22
    :goto_0
    if-ge v4, v2, :cond_2

    .line 23
    .line 24
    aget-object v5, v1, v4

    .line 25
    .line 26
    invoke-virtual {v5}, LL/b0;->q()Lo/n;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    goto/16 :goto_12

    .line 33
    .line 34
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object v1, v0, LB/u;->R:LL/k0;

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    const/4 v4, -0x1

    .line 41
    if-eqz v1, :cond_a

    .line 42
    .line 43
    iget v1, v1, LL/k0;->a:I

    .line 44
    .line 45
    new-array v5, v1, [I

    .line 46
    .line 47
    iput-object v5, v0, LB/u;->T:[I

    .line 48
    .line 49
    invoke-static {v5, v4}, Ljava/util/Arrays;->fill([II)V

    .line 50
    .line 51
    .line 52
    move v4, v3

    .line 53
    :goto_1
    if-ge v4, v1, :cond_9

    .line 54
    .line 55
    move v5, v3

    .line 56
    :goto_2
    iget-object v6, v0, LB/u;->E:[LB/t;

    .line 57
    .line 58
    array-length v7, v6

    .line 59
    if-ge v5, v7, :cond_8

    .line 60
    .line 61
    aget-object v6, v6, v5

    .line 62
    .line 63
    invoke-virtual {v6}, LL/b0;->q()Lo/n;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-static {v6}, Lr/k;->h(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v7, v0, LB/u;->R:LL/k0;

    .line 71
    .line 72
    invoke-virtual {v7, v4}, LL/k0;->a(I)Lo/P;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    iget-object v7, v7, Lo/P;->d:[Lo/n;

    .line 77
    .line 78
    aget-object v7, v7, v3

    .line 79
    .line 80
    iget-object v8, v6, Lo/n;->n:Ljava/lang/String;

    .line 81
    .line 82
    iget-object v9, v7, Lo/n;->n:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v8}, Lo/C;->h(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    if-eq v10, v2, :cond_3

    .line 89
    .line 90
    invoke-static {v9}, Lo/C;->h(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-ne v10, v6, :cond_7

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    sget v10, Lr/w;->a:I

    .line 98
    .line 99
    invoke-static {v8, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-nez v9, :cond_4

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_4
    const-string v9, "application/cea-608"

    .line 107
    .line 108
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-nez v9, :cond_5

    .line 113
    .line 114
    const-string v9, "application/cea-708"

    .line 115
    .line 116
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_6

    .line 121
    .line 122
    :cond_5
    iget v6, v6, Lo/n;->H:I

    .line 123
    .line 124
    iget v7, v7, Lo/n;->H:I

    .line 125
    .line 126
    if-ne v6, v7, :cond_7

    .line 127
    .line 128
    :cond_6
    :goto_3
    iget-object v6, v0, LB/u;->T:[I

    .line 129
    .line 130
    aput v5, v6, v4

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_8
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_9
    iget-object v1, v0, LB/u;->B:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    :goto_6
    if-ge v3, v2, :cond_1a

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    add-int/lit8 v3, v3, 0x1

    .line 152
    .line 153
    check-cast v4, LB/o;

    .line 154
    .line 155
    invoke-virtual {v4}, LB/o;->b()V

    .line 156
    .line 157
    .line 158
    goto :goto_6

    .line 159
    :cond_a
    iget-object v1, v0, LB/u;->E:[LB/t;

    .line 160
    .line 161
    array-length v1, v1

    .line 162
    const/4 v5, -0x2

    .line 163
    move v6, v3

    .line 164
    move v8, v4

    .line 165
    move v7, v5

    .line 166
    :goto_7
    const/4 v9, 0x1

    .line 167
    const/4 v10, 0x2

    .line 168
    if-ge v6, v1, :cond_10

    .line 169
    .line 170
    iget-object v11, v0, LB/u;->E:[LB/t;

    .line 171
    .line 172
    aget-object v11, v11, v6

    .line 173
    .line 174
    invoke-virtual {v11}, LL/b0;->q()Lo/n;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    invoke-static {v11}, Lr/k;->h(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    iget-object v11, v11, Lo/n;->n:Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v11}, Lo/C;->l(Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    if-eqz v12, :cond_b

    .line 188
    .line 189
    move v9, v10

    .line 190
    goto :goto_8

    .line 191
    :cond_b
    invoke-static {v11}, Lo/C;->i(Ljava/lang/String;)Z

    .line 192
    .line 193
    .line 194
    move-result v10

    .line 195
    if-eqz v10, :cond_c

    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_c
    invoke-static {v11}, Lo/C;->k(Ljava/lang/String;)Z

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    if-eqz v9, :cond_d

    .line 203
    .line 204
    move v9, v2

    .line 205
    goto :goto_8

    .line 206
    :cond_d
    move v9, v5

    .line 207
    :goto_8
    invoke-static {v9}, LB/u;->A(I)I

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    invoke-static {v7}, LB/u;->A(I)I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    if-le v10, v11, :cond_e

    .line 216
    .line 217
    move v8, v6

    .line 218
    move v7, v9

    .line 219
    goto :goto_9

    .line 220
    :cond_e
    if-ne v9, v7, :cond_f

    .line 221
    .line 222
    if-eq v8, v4, :cond_f

    .line 223
    .line 224
    move v8, v4

    .line 225
    :cond_f
    :goto_9
    add-int/lit8 v6, v6, 0x1

    .line 226
    .line 227
    goto :goto_7

    .line 228
    :cond_10
    iget-object v2, v0, LB/u;->m:LB/j;

    .line 229
    .line 230
    iget-object v2, v2, LB/j;->h:Lo/P;

    .line 231
    .line 232
    iget v5, v2, Lo/P;->a:I

    .line 233
    .line 234
    iput v4, v0, LB/u;->U:I

    .line 235
    .line 236
    new-array v4, v1, [I

    .line 237
    .line 238
    iput-object v4, v0, LB/u;->T:[I

    .line 239
    .line 240
    move v4, v3

    .line 241
    :goto_a
    if-ge v4, v1, :cond_11

    .line 242
    .line 243
    iget-object v6, v0, LB/u;->T:[I

    .line 244
    .line 245
    aput v4, v6, v4

    .line 246
    .line 247
    add-int/lit8 v4, v4, 0x1

    .line 248
    .line 249
    goto :goto_a

    .line 250
    :cond_11
    new-array v4, v1, [Lo/P;

    .line 251
    .line 252
    move v6, v3

    .line 253
    :goto_b
    if-ge v6, v1, :cond_18

    .line 254
    .line 255
    iget-object v11, v0, LB/u;->E:[LB/t;

    .line 256
    .line 257
    aget-object v11, v11, v6

    .line 258
    .line 259
    invoke-virtual {v11}, LL/b0;->q()Lo/n;

    .line 260
    .line 261
    .line 262
    move-result-object v11

    .line 263
    invoke-static {v11}, Lr/k;->h(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    iget-object v12, v0, LB/u;->j:Ljava/lang/String;

    .line 267
    .line 268
    iget-object v13, v0, LB/u;->o:Lo/n;

    .line 269
    .line 270
    if-ne v6, v8, :cond_15

    .line 271
    .line 272
    new-array v14, v5, [Lo/n;

    .line 273
    .line 274
    move v15, v3

    .line 275
    :goto_c
    if-ge v15, v5, :cond_14

    .line 276
    .line 277
    iget-object v3, v2, Lo/P;->d:[Lo/n;

    .line 278
    .line 279
    aget-object v3, v3, v15

    .line 280
    .line 281
    if-ne v7, v9, :cond_12

    .line 282
    .line 283
    if-eqz v13, :cond_12

    .line 284
    .line 285
    invoke-virtual {v3, v13}, Lo/n;->d(Lo/n;)Lo/n;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    :cond_12
    if-ne v5, v9, :cond_13

    .line 290
    .line 291
    invoke-virtual {v11, v3}, Lo/n;->d(Lo/n;)Lo/n;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    goto :goto_d

    .line 296
    :cond_13
    invoke-static {v3, v11, v9}, LB/u;->x(Lo/n;Lo/n;Z)Lo/n;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    :goto_d
    aput-object v3, v14, v15

    .line 301
    .line 302
    add-int/lit8 v15, v15, 0x1

    .line 303
    .line 304
    const/4 v3, 0x0

    .line 305
    goto :goto_c

    .line 306
    :cond_14
    new-instance v3, Lo/P;

    .line 307
    .line 308
    invoke-direct {v3, v12, v14}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 309
    .line 310
    .line 311
    aput-object v3, v4, v6

    .line 312
    .line 313
    iput v6, v0, LB/u;->U:I

    .line 314
    .line 315
    const/4 v14, 0x0

    .line 316
    goto :goto_10

    .line 317
    :cond_15
    if-ne v7, v10, :cond_16

    .line 318
    .line 319
    iget-object v3, v11, Lo/n;->n:Ljava/lang/String;

    .line 320
    .line 321
    invoke-static {v3}, Lo/C;->i(Ljava/lang/String;)Z

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    if-eqz v3, :cond_16

    .line 326
    .line 327
    goto :goto_e

    .line 328
    :cond_16
    const/4 v13, 0x0

    .line 329
    :goto_e
    new-instance v3, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    const-string v12, ":muxed:"

    .line 338
    .line 339
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    if-ge v6, v8, :cond_17

    .line 343
    .line 344
    move v12, v6

    .line 345
    goto :goto_f

    .line 346
    :cond_17
    add-int/lit8 v12, v6, -0x1

    .line 347
    .line 348
    :goto_f
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    new-instance v12, Lo/P;

    .line 356
    .line 357
    const/4 v14, 0x0

    .line 358
    invoke-static {v13, v11, v14}, LB/u;->x(Lo/n;Lo/n;Z)Lo/n;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    filled-new-array {v11}, [Lo/n;

    .line 363
    .line 364
    .line 365
    move-result-object v11

    .line 366
    invoke-direct {v12, v3, v11}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 367
    .line 368
    .line 369
    aput-object v12, v4, v6

    .line 370
    .line 371
    :goto_10
    add-int/lit8 v6, v6, 0x1

    .line 372
    .line 373
    move v3, v14

    .line 374
    goto :goto_b

    .line 375
    :cond_18
    move v14, v3

    .line 376
    invoke-virtual {v0, v4}, LB/u;->w([Lo/P;)LL/k0;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    iput-object v1, v0, LB/u;->R:LL/k0;

    .line 381
    .line 382
    iget-object v1, v0, LB/u;->S:Ljava/util/Set;

    .line 383
    .line 384
    if-nez v1, :cond_19

    .line 385
    .line 386
    move v3, v9

    .line 387
    goto :goto_11

    .line 388
    :cond_19
    move v3, v14

    .line 389
    :goto_11
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 390
    .line 391
    .line 392
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 393
    .line 394
    iput-object v1, v0, LB/u;->S:Ljava/util/Set;

    .line 395
    .line 396
    iput-boolean v9, v0, LB/u;->M:Z

    .line 397
    .line 398
    iget-object v1, v0, LB/u;->l:LA/c;

    .line 399
    .line 400
    invoke-virtual {v1}, LA/c;->H()V

    .line 401
    .line 402
    .line 403
    :cond_1a
    :goto_12
    return-void
.end method

.method public final D()V
    .locals 3

    .line 1
    iget-object v0, p0, LB/u;->s:LP/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LP/p;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB/u;->m:LB/j;

    .line 7
    .line 8
    iget-object v1, v0, LB/j;->n:LL/b;

    .line 9
    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    iget-object v1, v0, LB/j;->o:Landroid/net/Uri;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-boolean v2, v0, LB/j;->s:Z

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v0, v0, LB/j;->g:LC/c;

    .line 21
    .line 22
    iget-object v0, v0, LC/c;->m:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LC/b;

    .line 29
    .line 30
    iget-object v1, v0, LC/b;->k:LP/p;

    .line 31
    .line 32
    invoke-virtual {v1}, LP/p;->a()V

    .line 33
    .line 34
    .line 35
    iget-object v0, v0, LC/b;->s:Ljava/io/IOException;

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    throw v0

    .line 41
    :cond_1
    :goto_0
    return-void

    .line 42
    :cond_2
    throw v1
.end method

.method public final E(II)LT/I;
    .locals 10

    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LB/u;->h0:Ljava/util/Set;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v3, p0, LB/u;->G:Ljava/util/HashSet;

    .line 13
    .line 14
    iget-object v4, p0, LB/u;->H:Landroid/util/SparseIntArray;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Lr/k;->c(Z)V

    .line 28
    .line 29
    .line 30
    const/4 v0, -0x1

    .line 31
    invoke-virtual {v4, p2, v0}, Landroid/util/SparseIntArray;->get(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-ne v1, v0, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v3, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, LB/u;->F:[I

    .line 49
    .line 50
    aput p1, v0, v1

    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, LB/u;->F:[I

    .line 53
    .line 54
    aget v0, v0, v1

    .line 55
    .line 56
    if-ne v0, p1, :cond_2

    .line 57
    .line 58
    iget-object v0, p0, LB/u;->E:[LB/t;

    .line 59
    .line 60
    aget-object v5, v0, v1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-static {p1, p2}, LB/u;->j(II)LT/n;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    move v0, v2

    .line 69
    :goto_0
    iget-object v1, p0, LB/u;->E:[LB/t;

    .line 70
    .line 71
    array-length v6, v1

    .line 72
    if-ge v0, v6, :cond_5

    .line 73
    .line 74
    iget-object v6, p0, LB/u;->F:[I

    .line 75
    .line 76
    aget v6, v6, v0

    .line 77
    .line 78
    if-ne v6, p1, :cond_4

    .line 79
    .line 80
    aget-object v5, v1, v0

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    :goto_1
    if-nez v5, :cond_d

    .line 87
    .line 88
    iget-boolean v0, p0, LB/u;->d0:Z

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    invoke-static {p1, p2}, LB/u;->j(II)LT/n;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1

    .line 97
    :cond_6
    iget-object v0, p0, LB/u;->E:[LB/t;

    .line 98
    .line 99
    array-length v0, v0

    .line 100
    const/4 v1, 0x1

    .line 101
    if-eq p2, v1, :cond_7

    .line 102
    .line 103
    const/4 v5, 0x2

    .line 104
    if-ne p2, v5, :cond_8

    .line 105
    .line 106
    :cond_7
    move v2, v1

    .line 107
    :cond_8
    new-instance v5, LB/t;

    .line 108
    .line 109
    iget-object v6, p0, LB/u;->q:LA/f;

    .line 110
    .line 111
    iget-object v7, p0, LB/u;->C:Ljava/util/Map;

    .line 112
    .line 113
    iget-object v8, p0, LB/u;->n:LP/e;

    .line 114
    .line 115
    iget-object v9, p0, LB/u;->p:LA/j;

    .line 116
    .line 117
    invoke-direct {v5, v8, v9, v6, v7}, LB/t;-><init>(LP/e;LA/j;LA/f;Ljava/util/Map;)V

    .line 118
    .line 119
    .line 120
    iget-wide v6, p0, LB/u;->Y:J

    .line 121
    .line 122
    iput-wide v6, v5, LL/b0;->t:J

    .line 123
    .line 124
    if-eqz v2, :cond_9

    .line 125
    .line 126
    iget-object v6, p0, LB/u;->f0:Lo/k;

    .line 127
    .line 128
    iput-object v6, v5, LB/t;->I:Lo/k;

    .line 129
    .line 130
    iput-boolean v1, v5, LL/b0;->z:Z

    .line 131
    .line 132
    :cond_9
    iget-wide v6, p0, LB/u;->e0:J

    .line 133
    .line 134
    iget-wide v8, v5, LL/b0;->F:J

    .line 135
    .line 136
    cmp-long v8, v8, v6

    .line 137
    .line 138
    if-eqz v8, :cond_a

    .line 139
    .line 140
    iput-wide v6, v5, LL/b0;->F:J

    .line 141
    .line 142
    iput-boolean v1, v5, LL/b0;->z:Z

    .line 143
    .line 144
    :cond_a
    iget-object v6, p0, LB/u;->g0:LB/l;

    .line 145
    .line 146
    if-eqz v6, :cond_b

    .line 147
    .line 148
    iget v6, v6, LB/l;->t:I

    .line 149
    .line 150
    int-to-long v6, v6

    .line 151
    iput-wide v6, v5, LL/b0;->C:J

    .line 152
    .line 153
    :cond_b
    iput-object p0, v5, LL/b0;->f:LL/a0;

    .line 154
    .line 155
    iget-object v6, p0, LB/u;->F:[I

    .line 156
    .line 157
    add-int/lit8 v7, v0, 0x1

    .line 158
    .line 159
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    iput-object v6, p0, LB/u;->F:[I

    .line 164
    .line 165
    aput p1, v6, v0

    .line 166
    .line 167
    iget-object p1, p0, LB/u;->E:[LB/t;

    .line 168
    .line 169
    sget v6, Lr/w;->a:I

    .line 170
    .line 171
    array-length v6, p1

    .line 172
    add-int/2addr v6, v1

    .line 173
    invoke-static {p1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    array-length p1, p1

    .line 178
    aput-object v5, v1, p1

    .line 179
    .line 180
    check-cast v1, [LB/t;

    .line 181
    .line 182
    iput-object v1, p0, LB/u;->E:[LB/t;

    .line 183
    .line 184
    iget-object p1, p0, LB/u;->X:[Z

    .line 185
    .line 186
    invoke-static {p1, v7}, Ljava/util/Arrays;->copyOf([ZI)[Z

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    iput-object p1, p0, LB/u;->X:[Z

    .line 191
    .line 192
    aput-boolean v2, p1, v0

    .line 193
    .line 194
    iget-boolean p1, p0, LB/u;->V:Z

    .line 195
    .line 196
    or-int/2addr p1, v2

    .line 197
    iput-boolean p1, p0, LB/u;->V:Z

    .line 198
    .line 199
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {v3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    invoke-virtual {v4, p2, v0}, Landroid/util/SparseIntArray;->append(II)V

    .line 207
    .line 208
    .line 209
    invoke-static {p2}, LB/u;->A(I)I

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    iget v1, p0, LB/u;->J:I

    .line 214
    .line 215
    invoke-static {v1}, LB/u;->A(I)I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-le p1, v1, :cond_c

    .line 220
    .line 221
    iput v0, p0, LB/u;->K:I

    .line 222
    .line 223
    iput p2, p0, LB/u;->J:I

    .line 224
    .line 225
    :cond_c
    iget-object p1, p0, LB/u;->W:[Z

    .line 226
    .line 227
    invoke-static {p1, v7}, Ljava/util/Arrays;->copyOf([ZI)[Z

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    iput-object p1, p0, LB/u;->W:[Z

    .line 232
    .line 233
    :cond_d
    const/4 p1, 0x5

    .line 234
    if-ne p2, p1, :cond_f

    .line 235
    .line 236
    iget-object p1, p0, LB/u;->I:LB/s;

    .line 237
    .line 238
    if-nez p1, :cond_e

    .line 239
    .line 240
    new-instance p1, LB/s;

    .line 241
    .line 242
    iget p2, p0, LB/u;->u:I

    .line 243
    .line 244
    invoke-direct {p1, v5, p2}, LB/s;-><init>(LT/I;I)V

    .line 245
    .line 246
    .line 247
    iput-object p1, p0, LB/u;->I:LB/s;

    .line 248
    .line 249
    :cond_e
    iget-object p1, p0, LB/u;->I:LB/s;

    .line 250
    .line 251
    return-object p1

    .line 252
    :cond_f
    return-object v5
.end method

.method public final varargs F([Lo/P;[I)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, LB/u;->w([Lo/P;)LL/k0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LB/u;->R:LL/k0;

    .line 6
    .line 7
    new-instance p1, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LB/u;->S:Ljava/util/Set;

    .line 13
    .line 14
    array-length p1, p2

    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    if-ge v1, p1, :cond_0

    .line 18
    .line 19
    aget v2, p2, v1

    .line 20
    .line 21
    iget-object v3, p0, LB/u;->S:Ljava/util/Set;

    .line 22
    .line 23
    iget-object v4, p0, LB/u;->R:LL/k0;

    .line 24
    .line 25
    invoke-virtual {v4, v2}, LL/k0;->a(I)Lo/P;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iput v0, p0, LB/u;->U:I

    .line 36
    .line 37
    new-instance p1, LB/r;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    iget-object v0, p0, LB/u;->l:LA/c;

    .line 41
    .line 42
    invoke-direct {p1, v0, p2}, LB/r;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, LB/u;->A:Landroid/os/Handler;

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    iput-boolean p1, p0, LB/u;->M:Z

    .line 52
    .line 53
    return-void
.end method

.method public final G()V
    .locals 6

    .line 1
    iget-object v0, p0, LB/u;->E:[LB/t;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    iget-boolean v5, p0, LB/u;->a0:Z

    .line 11
    .line 12
    invoke-virtual {v4, v5}, LL/b0;->y(Z)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-boolean v2, p0, LB/u;->a0:Z

    .line 19
    .line 20
    return-void
.end method

.method public final H(JZ)Z
    .locals 8

    .line 1
    iput-wide p1, p0, LB/u;->Y:J

    .line 2
    .line 3
    invoke-virtual {p0}, LB/u;->B()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-wide p1, p0, LB/u;->Z:J

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    iget-object v0, p0, LB/u;->m:LB/j;

    .line 14
    .line 15
    iget-boolean v0, v0, LB/j;->p:Z

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    iget-object v3, p0, LB/u;->w:Ljava/util/ArrayList;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    move v0, v4

    .line 24
    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-ge v0, v5, :cond_2

    .line 29
    .line 30
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, LB/l;

    .line 35
    .line 36
    iget-wide v6, v5, LM/f;->p:J

    .line 37
    .line 38
    cmp-long v6, v6, p1

    .line 39
    .line 40
    if-nez v6, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v5, v2

    .line 47
    :goto_1
    iget-boolean v0, p0, LB/u;->L:Z

    .line 48
    .line 49
    if-eqz v0, :cond_7

    .line 50
    .line 51
    if-nez p3, :cond_7

    .line 52
    .line 53
    iget-object p3, p0, LB/u;->E:[LB/t;

    .line 54
    .line 55
    array-length p3, p3

    .line 56
    move v0, v4

    .line 57
    :goto_2
    if-ge v0, p3, :cond_6

    .line 58
    .line 59
    iget-object v6, p0, LB/u;->E:[LB/t;

    .line 60
    .line 61
    aget-object v6, v6, v0

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    invoke-virtual {v5, v0}, LB/l;->f(I)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-virtual {v6, v7}, LL/b0;->z(I)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    invoke-virtual {v6, p1, p2, v4}, LL/b0;->A(JZ)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    :goto_3
    if-nez v6, :cond_5

    .line 79
    .line 80
    iget-object v6, p0, LB/u;->X:[Z

    .line 81
    .line 82
    aget-boolean v6, v6, v0

    .line 83
    .line 84
    if-nez v6, :cond_4

    .line 85
    .line 86
    iget-boolean v6, p0, LB/u;->V:Z

    .line 87
    .line 88
    if-nez v6, :cond_5

    .line 89
    .line 90
    :cond_4
    move p3, v4

    .line 91
    goto :goto_4

    .line 92
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_6
    move p3, v1

    .line 96
    :goto_4
    if-eqz p3, :cond_7

    .line 97
    .line 98
    return v4

    .line 99
    :cond_7
    iput-wide p1, p0, LB/u;->Z:J

    .line 100
    .line 101
    iput-boolean v4, p0, LB/u;->c0:Z

    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, LB/u;->s:LP/p;

    .line 107
    .line 108
    invoke-virtual {p1}, LP/p;->d()Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-eqz p2, :cond_9

    .line 113
    .line 114
    iget-boolean p2, p0, LB/u;->L:Z

    .line 115
    .line 116
    if-eqz p2, :cond_8

    .line 117
    .line 118
    iget-object p2, p0, LB/u;->E:[LB/t;

    .line 119
    .line 120
    array-length p3, p2

    .line 121
    :goto_5
    if-ge v4, p3, :cond_8

    .line 122
    .line 123
    aget-object v0, p2, v4

    .line 124
    .line 125
    invoke-virtual {v0}, LL/b0;->g()V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v4, v4, 0x1

    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_8
    invoke-virtual {p1}, LP/p;->b()V

    .line 132
    .line 133
    .line 134
    return v1

    .line 135
    :cond_9
    iput-object v2, p1, LP/p;->l:Ljava/io/IOException;

    .line 136
    .line 137
    invoke-virtual {p0}, LB/u;->G()V

    .line 138
    .line 139
    .line 140
    return v1
.end method

.method public final a()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LB/u;->M:Z

    .line 2
    .line 3
    invoke-static {v0}, Lr/k;->g(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB/u;->R:LL/k0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LB/u;->S:Ljava/util/Set;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c(LP/l;JJLjava/io/IOException;I)LA0/g;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p6

    .line 4
    .line 5
    move-object/from16 v1, p1

    .line 6
    .line 7
    check-cast v1, LM/f;

    .line 8
    .line 9
    instance-of v2, v1, LB/l;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    move-object v3, v1

    .line 14
    check-cast v3, LB/l;

    .line 15
    .line 16
    iget-boolean v3, v3, LB/l;->T:Z

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    instance-of v3, v12, Lt/u;

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    move-object v3, v12

    .line 25
    check-cast v3, Lt/u;

    .line 26
    .line 27
    iget v3, v3, Lt/u;->m:I

    .line 28
    .line 29
    const/16 v4, 0x19a

    .line 30
    .line 31
    if-eq v3, v4, :cond_0

    .line 32
    .line 33
    const/16 v4, 0x194

    .line 34
    .line 35
    if-ne v3, v4, :cond_1

    .line 36
    .line 37
    :cond_0
    sget-object v1, LP/p;->m:LA0/g;

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_1
    iget-object v3, v1, LM/f;->r:Lt/y;

    .line 41
    .line 42
    iget-wide v3, v3, Lt/y;->k:J

    .line 43
    .line 44
    move v5, v2

    .line 45
    new-instance v2, LL/u;

    .line 46
    .line 47
    iget-object v6, v1, LM/f;->r:Lt/y;

    .line 48
    .line 49
    iget-object v6, v6, Lt/y;->l:Landroid/net/Uri;

    .line 50
    .line 51
    move-wide/from16 v6, p4

    .line 52
    .line 53
    invoke-direct {v2, v6, v7}, LL/u;-><init>(J)V

    .line 54
    .line 55
    .line 56
    iget-wide v6, v1, LM/f;->p:J

    .line 57
    .line 58
    invoke-static {v6, v7}, Lr/w;->V(J)J

    .line 59
    .line 60
    .line 61
    iget-wide v6, v1, LM/f;->q:J

    .line 62
    .line 63
    invoke-static {v6, v7}, Lr/w;->V(J)J

    .line 64
    .line 65
    .line 66
    new-instance v6, LE/B;

    .line 67
    .line 68
    move/from16 v7, p7

    .line 69
    .line 70
    invoke-direct {v6, v12, v7}, LE/B;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    iget-object v7, v0, LB/u;->m:LB/j;

    .line 74
    .line 75
    iget-object v8, v7, LB/j;->q:LO/t;

    .line 76
    .line 77
    invoke-static {v8}, La/a;->m(LO/t;)LP/i;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    iget-object v9, v0, LB/u;->r:LB/k;

    .line 82
    .line 83
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {v8, v6}, LB/k;->F(LP/i;LE/B;)LA0/g;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    const/4 v9, 0x0

    .line 91
    if-eqz v8, :cond_2

    .line 92
    .line 93
    iget v10, v8, LA0/g;->a:I

    .line 94
    .line 95
    const/4 v11, 0x2

    .line 96
    if-ne v10, v11, :cond_2

    .line 97
    .line 98
    iget-wide v10, v8, LA0/g;->b:J

    .line 99
    .line 100
    iget-object v8, v7, LB/j;->q:LO/t;

    .line 101
    .line 102
    iget-object v7, v7, LB/j;->h:Lo/P;

    .line 103
    .line 104
    iget-object v13, v1, LM/f;->m:Lo/n;

    .line 105
    .line 106
    invoke-virtual {v7, v13}, Lo/P;->a(Lo/n;)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    invoke-interface {v8, v7}, LO/t;->u(I)I

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    invoke-interface {v8, v10, v11, v7}, LO/t;->i(JI)Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    move v14, v7

    .line 119
    goto :goto_0

    .line 120
    :cond_2
    move v14, v9

    .line 121
    :goto_0
    if-eqz v14, :cond_6

    .line 122
    .line 123
    if-eqz v5, :cond_5

    .line 124
    .line 125
    const-wide/16 v5, 0x0

    .line 126
    .line 127
    cmp-long v3, v3, v5

    .line 128
    .line 129
    if-nez v3, :cond_5

    .line 130
    .line 131
    iget-object v3, v0, LB/u;->w:Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    const/4 v5, 0x1

    .line 138
    sub-int/2addr v4, v5

    .line 139
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    check-cast v4, LB/l;

    .line 144
    .line 145
    if-ne v4, v1, :cond_3

    .line 146
    .line 147
    move v9, v5

    .line 148
    :cond_3
    invoke-static {v9}, Lr/k;->g(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-eqz v4, :cond_4

    .line 156
    .line 157
    iget-wide v3, v0, LB/u;->Y:J

    .line 158
    .line 159
    iput-wide v3, v0, LB/u;->Z:J

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_4
    invoke-static {v3}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, LB/l;

    .line 167
    .line 168
    iput-boolean v5, v3, LB/l;->S:Z

    .line 169
    .line 170
    :cond_5
    :goto_1
    sget-object v3, LP/p;->n:LA0/g;

    .line 171
    .line 172
    :goto_2
    move-object v15, v3

    .line 173
    goto :goto_3

    .line 174
    :cond_6
    invoke-static {v6}, LB/k;->I(LE/B;)J

    .line 175
    .line 176
    .line 177
    move-result-wide v3

    .line 178
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    cmp-long v5, v3, v5

    .line 184
    .line 185
    if-eqz v5, :cond_7

    .line 186
    .line 187
    new-instance v5, LA0/g;

    .line 188
    .line 189
    const/4 v6, 0x0

    .line 190
    invoke-direct {v5, v9, v3, v4, v6}, LA0/g;-><init>(IJZ)V

    .line 191
    .line 192
    .line 193
    move-object v3, v5

    .line 194
    goto :goto_2

    .line 195
    :cond_7
    sget-object v3, LP/p;->o:LA0/g;

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :goto_3
    invoke-virtual {v15}, LA0/g;->a()Z

    .line 199
    .line 200
    .line 201
    move-result v16

    .line 202
    xor-int/lit8 v13, v16, 0x1

    .line 203
    .line 204
    iget v3, v1, LM/f;->l:I

    .line 205
    .line 206
    iget-object v5, v1, LM/f;->m:Lo/n;

    .line 207
    .line 208
    iget v6, v1, LM/f;->n:I

    .line 209
    .line 210
    iget-object v7, v1, LM/f;->o:Ljava/lang/Object;

    .line 211
    .line 212
    iget-wide v8, v1, LM/f;->p:J

    .line 213
    .line 214
    iget-wide v10, v1, LM/f;->q:J

    .line 215
    .line 216
    iget-object v1, v0, LB/u;->t:LA/f;

    .line 217
    .line 218
    iget v4, v0, LB/u;->k:I

    .line 219
    .line 220
    invoke-virtual/range {v1 .. v13}, LA/f;->f(LL/u;IILo/n;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 221
    .line 222
    .line 223
    if-nez v16, :cond_8

    .line 224
    .line 225
    const/4 v1, 0x0

    .line 226
    iput-object v1, v0, LB/u;->D:LM/f;

    .line 227
    .line 228
    :cond_8
    if-eqz v14, :cond_a

    .line 229
    .line 230
    iget-boolean v1, v0, LB/u;->M:Z

    .line 231
    .line 232
    if-nez v1, :cond_9

    .line 233
    .line 234
    new-instance v1, Lv/L;

    .line 235
    .line 236
    invoke-direct {v1}, Lv/L;-><init>()V

    .line 237
    .line 238
    .line 239
    iget-wide v2, v0, LB/u;->Y:J

    .line 240
    .line 241
    iput-wide v2, v1, Lv/L;->a:J

    .line 242
    .line 243
    new-instance v2, Lv/M;

    .line 244
    .line 245
    invoke-direct {v2, v1}, Lv/M;-><init>(Lv/L;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v2}, LB/u;->o(Lv/M;)Z

    .line 249
    .line 250
    .line 251
    return-object v15

    .line 252
    :cond_9
    iget-object v1, v0, LB/u;->l:LA/c;

    .line 253
    .line 254
    invoke-virtual {v1, v0}, LA/c;->s(LL/e0;)V

    .line 255
    .line 256
    .line 257
    :cond_a
    return-object v15
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LB/u;->s:LP/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LP/p;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, LB/u;->E:[LB/t;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-virtual {v3}, LL/b0;->x()V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public final g()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LB/u;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, LB/u;->Z:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, LB/u;->c0:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-wide/high16 v0, -0x8000000000000000L

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    invoke-virtual {p0}, LB/u;->z()LB/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-wide v0, v0, LM/f;->q:J

    .line 22
    .line 23
    return-wide v0
.end method

.method public final k()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LB/u;->d0:Z

    .line 3
    .line 4
    iget-object v0, p0, LB/u;->A:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, LB/u;->z:LB/q;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final l(LP/l;JJ)V
    .locals 12

    .line 1
    check-cast p1, LM/f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LB/u;->D:LM/f;

    .line 5
    .line 6
    instance-of v0, p1, LB/e;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, LB/e;

    .line 12
    .line 13
    iget-object v1, v0, LB/e;->s:[B

    .line 14
    .line 15
    iget-object v2, p0, LB/u;->m:LB/j;

    .line 16
    .line 17
    iput-object v1, v2, LB/j;->m:[B

    .line 18
    .line 19
    iget-object v1, v2, LB/j;->j:LA/c;

    .line 20
    .line 21
    iget-object v2, v0, LM/f;->k:Lt/k;

    .line 22
    .line 23
    iget-object v2, v2, Lt/k;->a:Landroid/net/Uri;

    .line 24
    .line 25
    iget-object v0, v0, LB/e;->u:[B

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object v1, v1, LA/c;->k:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, LB/d;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2, v0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, [B

    .line 42
    .line 43
    :cond_0
    new-instance v2, LL/u;

    .line 44
    .line 45
    iget-wide v0, p1, LM/f;->j:J

    .line 46
    .line 47
    iget-object v0, p1, LM/f;->r:Lt/y;

    .line 48
    .line 49
    iget-object v0, v0, Lt/y;->l:Landroid/net/Uri;

    .line 50
    .line 51
    move-wide/from16 v0, p4

    .line 52
    .line 53
    invoke-direct {v2, v0, v1}, LL/u;-><init>(J)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, LB/u;->r:LB/k;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    iget v3, p1, LM/f;->l:I

    .line 62
    .line 63
    iget-object v5, p1, LM/f;->m:Lo/n;

    .line 64
    .line 65
    iget v6, p1, LM/f;->n:I

    .line 66
    .line 67
    iget-object v7, p1, LM/f;->o:Ljava/lang/Object;

    .line 68
    .line 69
    iget-wide v8, p1, LM/f;->p:J

    .line 70
    .line 71
    iget-wide v10, p1, LM/f;->q:J

    .line 72
    .line 73
    iget-object v1, p0, LB/u;->t:LA/f;

    .line 74
    .line 75
    iget v4, p0, LB/u;->k:I

    .line 76
    .line 77
    invoke-virtual/range {v1 .. v11}, LA/f;->e(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 78
    .line 79
    .line 80
    iget-boolean p1, p0, LB/u;->M:Z

    .line 81
    .line 82
    if-nez p1, :cond_1

    .line 83
    .line 84
    new-instance p1, Lv/L;

    .line 85
    .line 86
    invoke-direct {p1}, Lv/L;-><init>()V

    .line 87
    .line 88
    .line 89
    iget-wide v0, p0, LB/u;->Y:J

    .line 90
    .line 91
    iput-wide v0, p1, Lv/L;->a:J

    .line 92
    .line 93
    new-instance v0, Lv/M;

    .line 94
    .line 95
    invoke-direct {v0, p1}, Lv/M;-><init>(Lv/L;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, LB/u;->o(Lv/M;)Z

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    iget-object p1, p0, LB/u;->l:LA/c;

    .line 103
    .line 104
    invoke-virtual {p1, p0}, LA/c;->s(LL/e0;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final m(LP/l;JJZ)V
    .locals 12

    .line 1
    check-cast p1, LM/f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LB/u;->D:LM/f;

    .line 5
    .line 6
    new-instance v2, LL/u;

    .line 7
    .line 8
    iget-wide v0, p1, LM/f;->j:J

    .line 9
    .line 10
    iget-object v0, p1, LM/f;->r:Lt/y;

    .line 11
    .line 12
    iget-object v0, v0, Lt/y;->l:Landroid/net/Uri;

    .line 13
    .line 14
    move-wide/from16 v0, p4

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, LL/u;-><init>(J)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LB/u;->r:LB/k;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget v3, p1, LM/f;->l:I

    .line 25
    .line 26
    iget-object v5, p1, LM/f;->m:Lo/n;

    .line 27
    .line 28
    iget v6, p1, LM/f;->n:I

    .line 29
    .line 30
    iget-object v7, p1, LM/f;->o:Ljava/lang/Object;

    .line 31
    .line 32
    iget-wide v8, p1, LM/f;->p:J

    .line 33
    .line 34
    iget-wide v10, p1, LM/f;->q:J

    .line 35
    .line 36
    iget-object v1, p0, LB/u;->t:LA/f;

    .line 37
    .line 38
    iget v4, p0, LB/u;->k:I

    .line 39
    .line 40
    invoke-virtual/range {v1 .. v11}, LA/f;->c(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 41
    .line 42
    .line 43
    if-nez p6, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, LB/u;->B()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_0

    .line 50
    .line 51
    iget p1, p0, LB/u;->N:I

    .line 52
    .line 53
    if-nez p1, :cond_1

    .line 54
    .line 55
    :cond_0
    invoke-virtual {p0}, LB/u;->G()V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget p1, p0, LB/u;->N:I

    .line 59
    .line 60
    if-lez p1, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, LB/u;->l:LA/c;

    .line 63
    .line 64
    invoke-virtual {p1, p0}, LA/c;->s(LL/e0;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    return-void
.end method

.method public final o(Lv/M;)Z
    .locals 68

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LB/u;->c0:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v0, LB/u;->s:LP/p;

    .line 9
    .line 10
    invoke-virtual {v1}, LP/p;->d()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, LP/p;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    :cond_0
    move/from16 v23, v2

    .line 23
    .line 24
    goto/16 :goto_35

    .line 25
    .line 26
    :cond_1
    invoke-virtual {v0}, LB/u;->B()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_3

    .line 31
    .line 32
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 33
    .line 34
    iget-wide v4, v0, LB/u;->Z:J

    .line 35
    .line 36
    iget-object v6, v0, LB/u;->E:[LB/t;

    .line 37
    .line 38
    array-length v7, v6

    .line 39
    move v8, v2

    .line 40
    :goto_0
    if-ge v8, v7, :cond_2

    .line 41
    .line 42
    aget-object v9, v6, v8

    .line 43
    .line 44
    iget-wide v10, v0, LB/u;->Z:J

    .line 45
    .line 46
    iput-wide v10, v9, LL/b0;->t:J

    .line 47
    .line 48
    add-int/lit8 v8, v8, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    :goto_1
    move-object v13, v3

    .line 52
    goto :goto_4

    .line 53
    :cond_3
    invoke-virtual {v0}, LB/u;->z()LB/l;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    iget-boolean v4, v3, LB/l;->Q:Z

    .line 58
    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    iget-wide v3, v3, LM/f;->q:J

    .line 62
    .line 63
    :goto_2
    move-wide v4, v3

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    iget-wide v4, v0, LB/u;->Y:J

    .line 66
    .line 67
    iget-wide v6, v3, LM/f;->p:J

    .line 68
    .line 69
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    goto :goto_2

    .line 74
    :goto_3
    iget-object v3, v0, LB/u;->x:Ljava/util/List;

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :goto_4
    iget-object v15, v0, LB/u;->v:LB/f;

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    iput-object v3, v15, LB/f;->b:Ljava/lang/Object;

    .line 81
    .line 82
    iput-boolean v2, v15, LB/f;->a:Z

    .line 83
    .line 84
    iput-object v3, v15, LB/f;->c:Ljava/lang/Object;

    .line 85
    .line 86
    iget-boolean v6, v0, LB/u;->M:Z

    .line 87
    .line 88
    if-nez v6, :cond_6

    .line 89
    .line 90
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-nez v6, :cond_5

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_5
    move/from16 v16, v2

    .line 98
    .line 99
    :goto_5
    move-object/from16 v17, v3

    .line 100
    .line 101
    goto :goto_7

    .line 102
    :cond_6
    :goto_6
    const/16 v16, 0x1

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :goto_7
    iget-object v3, v0, LB/u;->m:LB/j;

    .line 106
    .line 107
    iget-object v6, v3, LB/j;->j:LA/c;

    .line 108
    .line 109
    iget-object v8, v3, LB/j;->e:[Landroid/net/Uri;

    .line 110
    .line 111
    iget-object v9, v3, LB/j;->g:LC/c;

    .line 112
    .line 113
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    if-eqz v10, :cond_7

    .line 118
    .line 119
    move-object/from16 v10, v17

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_7
    invoke-static {v13}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    check-cast v10, LB/l;

    .line 127
    .line 128
    :goto_8
    if-nez v10, :cond_8

    .line 129
    .line 130
    const/4 v12, -0x1

    .line 131
    :goto_9
    move-object/from16 v14, p1

    .line 132
    .line 133
    move-object/from16 v19, v8

    .line 134
    .line 135
    goto :goto_a

    .line 136
    :cond_8
    iget-object v12, v3, LB/j;->h:Lo/P;

    .line 137
    .line 138
    iget-object v14, v10, LM/f;->m:Lo/n;

    .line 139
    .line 140
    invoke-virtual {v12, v14}, Lo/P;->a(Lo/n;)I

    .line 141
    .line 142
    .line 143
    move-result v12

    .line 144
    goto :goto_9

    .line 145
    :goto_a
    iget-wide v7, v14, Lv/M;->a:J

    .line 146
    .line 147
    sub-long v20, v4, v7

    .line 148
    .line 149
    move/from16 v22, v12

    .line 150
    .line 151
    iget-wide v11, v3, LB/j;->r:J

    .line 152
    .line 153
    move-object/from16 v24, v3

    .line 154
    .line 155
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    cmp-long v25, v11, v2

    .line 161
    .line 162
    if-eqz v25, :cond_9

    .line 163
    .line 164
    sub-long/2addr v11, v7

    .line 165
    goto :goto_b

    .line 166
    :cond_9
    move-wide v11, v2

    .line 167
    :goto_b
    move-wide/from16 v25, v2

    .line 168
    .line 169
    move-object/from16 v2, v24

    .line 170
    .line 171
    if-eqz v10, :cond_a

    .line 172
    .line 173
    iget-boolean v3, v2, LB/j;->p:Z

    .line 174
    .line 175
    if-nez v3, :cond_a

    .line 176
    .line 177
    move-object/from16 v24, v15

    .line 178
    .line 179
    iget-wide v14, v10, LM/f;->q:J

    .line 180
    .line 181
    move-object v3, v6

    .line 182
    move-wide/from16 v27, v7

    .line 183
    .line 184
    iget-wide v6, v10, LM/f;->p:J

    .line 185
    .line 186
    sub-long/2addr v14, v6

    .line 187
    sub-long v6, v20, v14

    .line 188
    .line 189
    move-object/from16 v29, v9

    .line 190
    .line 191
    const-wide/16 v8, 0x0

    .line 192
    .line 193
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 194
    .line 195
    .line 196
    move-result-wide v20

    .line 197
    cmp-long v6, v11, v25

    .line 198
    .line 199
    if-eqz v6, :cond_b

    .line 200
    .line 201
    sub-long/2addr v11, v14

    .line 202
    invoke-static {v8, v9, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 203
    .line 204
    .line 205
    move-result-wide v11

    .line 206
    goto :goto_c

    .line 207
    :cond_a
    move-object v3, v6

    .line 208
    move-wide/from16 v27, v7

    .line 209
    .line 210
    move-object/from16 v29, v9

    .line 211
    .line 212
    move-object/from16 v24, v15

    .line 213
    .line 214
    :cond_b
    :goto_c
    invoke-virtual {v2, v10, v4, v5}, LB/j;->a(LB/l;J)[LM/o;

    .line 215
    .line 216
    .line 217
    move-result-object v14

    .line 218
    iget-object v6, v2, LB/j;->q:LO/t;

    .line 219
    .line 220
    move-wide v7, v4

    .line 221
    move-object v4, v10

    .line 222
    move-wide/from16 v9, v20

    .line 223
    .line 224
    move-wide/from16 v20, v7

    .line 225
    .line 226
    move-object/from16 p1, v3

    .line 227
    .line 228
    move/from16 v3, v22

    .line 229
    .line 230
    move-wide/from16 v7, v27

    .line 231
    .line 232
    move-object/from16 v15, v29

    .line 233
    .line 234
    const/4 v5, -0x1

    .line 235
    invoke-interface/range {v6 .. v14}, LO/t;->h(JJJLjava/util/List;[LM/o;)V

    .line 236
    .line 237
    .line 238
    iget-object v6, v2, LB/j;->q:LO/t;

    .line 239
    .line 240
    invoke-interface {v6}, LO/t;->k()I

    .line 241
    .line 242
    .line 243
    move-result v12

    .line 244
    if-eq v3, v12, :cond_c

    .line 245
    .line 246
    const/4 v7, 0x1

    .line 247
    goto :goto_d

    .line 248
    :cond_c
    const/4 v7, 0x0

    .line 249
    :goto_d
    aget-object v11, v19, v12

    .line 250
    .line 251
    invoke-virtual {v15, v11}, LC/c;->d(Landroid/net/Uri;)Z

    .line 252
    .line 253
    .line 254
    move-result v6

    .line 255
    if-nez v6, :cond_d

    .line 256
    .line 257
    move-object/from16 v13, v24

    .line 258
    .line 259
    iput-object v11, v13, LB/f;->c:Ljava/lang/Object;

    .line 260
    .line 261
    iget-boolean v3, v2, LB/j;->s:Z

    .line 262
    .line 263
    iget-object v4, v2, LB/j;->o:Landroid/net/Uri;

    .line 264
    .line 265
    invoke-virtual {v11, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    and-int/2addr v3, v4

    .line 270
    iput-boolean v3, v2, LB/j;->s:Z

    .line 271
    .line 272
    iput-object v11, v2, LB/j;->o:Landroid/net/Uri;

    .line 273
    .line 274
    :goto_e
    move-object v15, v1

    .line 275
    goto/16 :goto_32

    .line 276
    .line 277
    :cond_d
    move-object/from16 v13, v24

    .line 278
    .line 279
    const/4 v6, 0x1

    .line 280
    invoke-virtual {v15, v6, v11}, LC/c;->a(ZLandroid/net/Uri;)LC/j;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    iget-wide v9, v8, LC/j;->h:J

    .line 288
    .line 289
    iget-boolean v6, v8, LC/n;->c:Z

    .line 290
    .line 291
    iput-boolean v6, v2, LB/j;->p:Z

    .line 292
    .line 293
    iget-boolean v6, v8, LC/j;->o:Z

    .line 294
    .line 295
    if-eqz v6, :cond_e

    .line 296
    .line 297
    move/from16 v22, v3

    .line 298
    .line 299
    move-object/from16 v24, v4

    .line 300
    .line 301
    move-wide/from16 v5, v25

    .line 302
    .line 303
    goto :goto_f

    .line 304
    :cond_e
    iget-wide v5, v8, LC/j;->u:J

    .line 305
    .line 306
    add-long/2addr v5, v9

    .line 307
    move/from16 v22, v3

    .line 308
    .line 309
    move-object/from16 v24, v4

    .line 310
    .line 311
    iget-wide v3, v15, LC/c;->w:J

    .line 312
    .line 313
    sub-long/2addr v5, v3

    .line 314
    :goto_f
    iput-wide v5, v2, LB/j;->r:J

    .line 315
    .line 316
    iget-wide v3, v15, LC/c;->w:J

    .line 317
    .line 318
    sub-long/2addr v9, v3

    .line 319
    move-object v3, v2

    .line 320
    move v5, v7

    .line 321
    move-object v6, v8

    .line 322
    move-wide v7, v9

    .line 323
    move-wide/from16 v9, v20

    .line 324
    .line 325
    move/from16 v14, v22

    .line 326
    .line 327
    move-object/from16 v4, v24

    .line 328
    .line 329
    const/4 v2, -0x1

    .line 330
    move-object/from16 v20, v11

    .line 331
    .line 332
    move/from16 v21, v12

    .line 333
    .line 334
    invoke-virtual/range {v3 .. v10}, LB/j;->c(LB/l;ZLC/j;JJ)Landroid/util/Pair;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    iget-object v12, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v12, Ljava/lang/Long;

    .line 341
    .line 342
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 343
    .line 344
    .line 345
    move-result-wide v27

    .line 346
    iget-object v11, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 347
    .line 348
    check-cast v11, Ljava/lang/Integer;

    .line 349
    .line 350
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 351
    .line 352
    .line 353
    move-result v11

    .line 354
    move-object/from16 v24, v3

    .line 355
    .line 356
    iget-wide v2, v6, LC/j;->k:J

    .line 357
    .line 358
    cmp-long v2, v27, v2

    .line 359
    .line 360
    if-gez v2, :cond_f

    .line 361
    .line 362
    if-eqz v4, :cond_f

    .line 363
    .line 364
    if-eqz v5, :cond_f

    .line 365
    .line 366
    aget-object v11, v19, v14

    .line 367
    .line 368
    const/4 v6, 0x1

    .line 369
    invoke-virtual {v15, v6, v11}, LC/c;->a(ZLandroid/net/Uri;)LC/j;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    iget-wide v5, v2, LC/j;->h:J

    .line 377
    .line 378
    iget-wide v7, v15, LC/c;->w:J

    .line 379
    .line 380
    sub-long v7, v5, v7

    .line 381
    .line 382
    const/4 v5, 0x0

    .line 383
    move-object v6, v2

    .line 384
    move-object/from16 v3, v24

    .line 385
    .line 386
    invoke-virtual/range {v3 .. v10}, LB/j;->c(LB/l;ZLC/j;JJ)Landroid/util/Pair;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    iget-object v5, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v5, Ljava/lang/Long;

    .line 393
    .line 394
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 395
    .line 396
    .line 397
    move-result-wide v27

    .line 398
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast v2, Ljava/lang/Integer;

    .line 401
    .line 402
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    move v5, v2

    .line 407
    move v2, v14

    .line 408
    :goto_10
    move-wide v9, v7

    .line 409
    move-object v8, v6

    .line 410
    move-wide/from16 v6, v27

    .line 411
    .line 412
    goto :goto_11

    .line 413
    :cond_f
    move-object/from16 v3, v24

    .line 414
    .line 415
    move v5, v11

    .line 416
    move-object/from16 v11, v20

    .line 417
    .line 418
    move/from16 v2, v21

    .line 419
    .line 420
    goto :goto_10

    .line 421
    :goto_11
    iget-object v12, v8, LC/j;->r:LS0/I;

    .line 422
    .line 423
    move-wide/from16 v21, v9

    .line 424
    .line 425
    iget-wide v9, v8, LC/j;->k:J

    .line 426
    .line 427
    move-wide/from16 v27, v9

    .line 428
    .line 429
    iget-object v9, v8, LC/n;->a:Ljava/lang/String;

    .line 430
    .line 431
    iget-boolean v10, v8, LC/n;->c:Z

    .line 432
    .line 433
    move/from16 v24, v10

    .line 434
    .line 435
    if-eq v2, v14, :cond_10

    .line 436
    .line 437
    const/4 v10, -0x1

    .line 438
    if-eq v14, v10, :cond_10

    .line 439
    .line 440
    aget-object v10, v19, v14

    .line 441
    .line 442
    iget-object v14, v15, LC/c;->m:Ljava/util/HashMap;

    .line 443
    .line 444
    invoke-virtual {v14, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v10

    .line 448
    check-cast v10, LC/b;

    .line 449
    .line 450
    if-eqz v10, :cond_10

    .line 451
    .line 452
    const/4 v14, 0x0

    .line 453
    iput-boolean v14, v10, LC/b;->t:Z

    .line 454
    .line 455
    :cond_10
    cmp-long v10, v6, v27

    .line 456
    .line 457
    if-gez v10, :cond_11

    .line 458
    .line 459
    new-instance v2, LL/b;

    .line 460
    .line 461
    invoke-direct {v2}, Ljava/io/IOException;-><init>()V

    .line 462
    .line 463
    .line 464
    iput-object v2, v3, LB/j;->n:LL/b;

    .line 465
    .line 466
    goto/16 :goto_e

    .line 467
    .line 468
    :cond_11
    iget-object v10, v8, LC/j;->s:LS0/I;

    .line 469
    .line 470
    sub-long v14, v6, v27

    .line 471
    .line 472
    long-to-int v14, v14

    .line 473
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 474
    .line 475
    .line 476
    move-result v15

    .line 477
    const-wide/16 v29, 0x1

    .line 478
    .line 479
    if-ne v14, v15, :cond_13

    .line 480
    .line 481
    const/4 v15, -0x1

    .line 482
    if-eq v5, v15, :cond_12

    .line 483
    .line 484
    goto :goto_12

    .line 485
    :cond_12
    const/4 v5, 0x0

    .line 486
    :goto_12
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 487
    .line 488
    .line 489
    move-result v14

    .line 490
    if-ge v5, v14, :cond_17

    .line 491
    .line 492
    new-instance v14, LB/i;

    .line 493
    .line 494
    invoke-interface {v10, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v10

    .line 498
    check-cast v10, LC/h;

    .line 499
    .line 500
    invoke-direct {v14, v10, v6, v7, v5}, LB/i;-><init>(LC/h;JI)V

    .line 501
    .line 502
    .line 503
    move-object v5, v14

    .line 504
    goto :goto_13

    .line 505
    :cond_13
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v15

    .line 509
    check-cast v15, LC/g;

    .line 510
    .line 511
    move/from16 v19, v14

    .line 512
    .line 513
    const/4 v14, -0x1

    .line 514
    if-ne v5, v14, :cond_14

    .line 515
    .line 516
    new-instance v5, LB/i;

    .line 517
    .line 518
    invoke-direct {v5, v15, v6, v7, v14}, LB/i;-><init>(LC/h;JI)V

    .line 519
    .line 520
    .line 521
    goto :goto_13

    .line 522
    :cond_14
    iget-object v14, v15, LC/g;->v:LS0/I;

    .line 523
    .line 524
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 525
    .line 526
    .line 527
    move-result v14

    .line 528
    if-ge v5, v14, :cond_15

    .line 529
    .line 530
    new-instance v10, LB/i;

    .line 531
    .line 532
    iget-object v14, v15, LC/g;->v:LS0/I;

    .line 533
    .line 534
    invoke-interface {v14, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v14

    .line 538
    check-cast v14, LC/h;

    .line 539
    .line 540
    invoke-direct {v10, v14, v6, v7, v5}, LB/i;-><init>(LC/h;JI)V

    .line 541
    .line 542
    .line 543
    move-object v5, v10

    .line 544
    goto :goto_13

    .line 545
    :cond_15
    const/16 v18, 0x1

    .line 546
    .line 547
    add-int/lit8 v14, v19, 0x1

    .line 548
    .line 549
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 550
    .line 551
    .line 552
    move-result v5

    .line 553
    if-ge v14, v5, :cond_16

    .line 554
    .line 555
    new-instance v5, LB/i;

    .line 556
    .line 557
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v10

    .line 561
    check-cast v10, LC/h;

    .line 562
    .line 563
    add-long v6, v6, v29

    .line 564
    .line 565
    const/4 v14, -0x1

    .line 566
    invoke-direct {v5, v10, v6, v7, v14}, LB/i;-><init>(LC/h;JI)V

    .line 567
    .line 568
    .line 569
    goto :goto_13

    .line 570
    :cond_16
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 571
    .line 572
    .line 573
    move-result v5

    .line 574
    if-nez v5, :cond_17

    .line 575
    .line 576
    new-instance v5, LB/i;

    .line 577
    .line 578
    const/4 v15, 0x0

    .line 579
    invoke-interface {v10, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v10

    .line 583
    check-cast v10, LC/h;

    .line 584
    .line 585
    add-long v6, v6, v29

    .line 586
    .line 587
    invoke-direct {v5, v10, v6, v7, v15}, LB/i;-><init>(LC/h;JI)V

    .line 588
    .line 589
    .line 590
    goto :goto_13

    .line 591
    :cond_17
    const/4 v5, 0x0

    .line 592
    :goto_13
    if-nez v5, :cond_1b

    .line 593
    .line 594
    iget-boolean v5, v8, LC/j;->o:Z

    .line 595
    .line 596
    if-nez v5, :cond_18

    .line 597
    .line 598
    iput-object v11, v13, LB/f;->c:Ljava/lang/Object;

    .line 599
    .line 600
    iget-boolean v2, v3, LB/j;->s:Z

    .line 601
    .line 602
    iget-object v4, v3, LB/j;->o:Landroid/net/Uri;

    .line 603
    .line 604
    invoke-virtual {v11, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    move-result v4

    .line 608
    and-int/2addr v2, v4

    .line 609
    iput-boolean v2, v3, LB/j;->s:Z

    .line 610
    .line 611
    iput-object v11, v3, LB/j;->o:Landroid/net/Uri;

    .line 612
    .line 613
    goto/16 :goto_e

    .line 614
    .line 615
    :cond_18
    if-nez v16, :cond_19

    .line 616
    .line 617
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 618
    .line 619
    .line 620
    move-result v5

    .line 621
    if-eqz v5, :cond_1a

    .line 622
    .line 623
    :cond_19
    const/4 v6, 0x1

    .line 624
    goto :goto_14

    .line 625
    :cond_1a
    new-instance v5, LB/i;

    .line 626
    .line 627
    invoke-static {v12}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v6

    .line 631
    check-cast v6, LC/h;

    .line 632
    .line 633
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 634
    .line 635
    .line 636
    move-result v7

    .line 637
    int-to-long v14, v7

    .line 638
    add-long v14, v27, v14

    .line 639
    .line 640
    sub-long v14, v14, v29

    .line 641
    .line 642
    const/4 v12, -0x1

    .line 643
    invoke-direct {v5, v6, v14, v15, v12}, LB/i;-><init>(LC/h;JI)V

    .line 644
    .line 645
    .line 646
    goto :goto_15

    .line 647
    :goto_14
    iput-boolean v6, v13, LB/f;->a:Z

    .line 648
    .line 649
    goto/16 :goto_e

    .line 650
    .line 651
    :cond_1b
    :goto_15
    iget-boolean v6, v5, LB/i;->d:Z

    .line 652
    .line 653
    iget-object v7, v5, LB/i;->a:LC/h;

    .line 654
    .line 655
    const/4 v14, 0x0

    .line 656
    iput-boolean v14, v3, LB/j;->s:Z

    .line 657
    .line 658
    const/4 v10, 0x0

    .line 659
    iput-object v10, v3, LB/j;->o:Landroid/net/Uri;

    .line 660
    .line 661
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 662
    .line 663
    .line 664
    iget-object v10, v7, LC/h;->k:LC/g;

    .line 665
    .line 666
    iget-wide v14, v7, LC/h;->n:J

    .line 667
    .line 668
    if-eqz v10, :cond_1d

    .line 669
    .line 670
    iget-object v10, v10, LC/h;->p:Ljava/lang/String;

    .line 671
    .line 672
    if-nez v10, :cond_1c

    .line 673
    .line 674
    goto :goto_17

    .line 675
    :cond_1c
    invoke-static {v9, v10}, Lr/k;->u(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 676
    .line 677
    .line 678
    move-result-object v10

    .line 679
    :goto_16
    move/from16 v16, v6

    .line 680
    .line 681
    const/4 v12, 0x1

    .line 682
    goto :goto_18

    .line 683
    :cond_1d
    :goto_17
    const/4 v10, 0x0

    .line 684
    goto :goto_16

    .line 685
    :goto_18
    invoke-virtual {v3, v10, v2, v12}, LB/j;->d(Landroid/net/Uri;IZ)LB/e;

    .line 686
    .line 687
    .line 688
    move-result-object v6

    .line 689
    iput-object v6, v13, LB/f;->b:Ljava/lang/Object;

    .line 690
    .line 691
    if-eqz v6, :cond_1e

    .line 692
    .line 693
    goto :goto_1f

    .line 694
    :cond_1e
    iget-object v6, v7, LC/h;->p:Ljava/lang/String;

    .line 695
    .line 696
    if-nez v6, :cond_1f

    .line 697
    .line 698
    const/4 v6, 0x0

    .line 699
    :goto_19
    move-wide/from16 v19, v14

    .line 700
    .line 701
    const/4 v12, 0x0

    .line 702
    goto :goto_1a

    .line 703
    :cond_1f
    invoke-static {v9, v6}, Lr/k;->u(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 704
    .line 705
    .line 706
    move-result-object v6

    .line 707
    goto :goto_19

    .line 708
    :goto_1a
    invoke-virtual {v3, v6, v2, v12}, LB/j;->d(Landroid/net/Uri;IZ)LB/e;

    .line 709
    .line 710
    .line 711
    move-result-object v14

    .line 712
    iput-object v14, v13, LB/f;->b:Ljava/lang/Object;

    .line 713
    .line 714
    if-eqz v14, :cond_20

    .line 715
    .line 716
    goto :goto_1f

    .line 717
    :cond_20
    if-nez v4, :cond_22

    .line 718
    .line 719
    sget-object v12, LB/l;->U:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 720
    .line 721
    :cond_21
    :goto_1b
    const/16 v56, 0x0

    .line 722
    .line 723
    goto :goto_1e

    .line 724
    :cond_22
    iget-object v12, v4, LB/l;->v:Landroid/net/Uri;

    .line 725
    .line 726
    invoke-virtual {v11, v12}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result v12

    .line 730
    if-eqz v12, :cond_23

    .line 731
    .line 732
    iget-boolean v12, v4, LB/l;->Q:Z

    .line 733
    .line 734
    if-eqz v12, :cond_23

    .line 735
    .line 736
    goto :goto_1b

    .line 737
    :cond_23
    add-long v14, v21, v19

    .line 738
    .line 739
    instance-of v12, v7, LC/e;

    .line 740
    .line 741
    if-eqz v12, :cond_26

    .line 742
    .line 743
    move-object v12, v7

    .line 744
    check-cast v12, LC/e;

    .line 745
    .line 746
    iget-boolean v12, v12, LC/e;->u:Z

    .line 747
    .line 748
    if-nez v12, :cond_25

    .line 749
    .line 750
    iget v12, v5, LB/i;->c:I

    .line 751
    .line 752
    if-nez v12, :cond_24

    .line 753
    .line 754
    if-eqz v24, :cond_24

    .line 755
    .line 756
    goto :goto_1c

    .line 757
    :cond_24
    const/16 v24, 0x0

    .line 758
    .line 759
    goto :goto_1d

    .line 760
    :cond_25
    :goto_1c
    const/16 v24, 0x1

    .line 761
    .line 762
    :cond_26
    :goto_1d
    if-eqz v24, :cond_27

    .line 763
    .line 764
    move-wide/from16 v27, v14

    .line 765
    .line 766
    iget-wide v14, v4, LM/f;->q:J

    .line 767
    .line 768
    cmp-long v12, v27, v14

    .line 769
    .line 770
    if-gez v12, :cond_21

    .line 771
    .line 772
    :cond_27
    const/16 v56, 0x1

    .line 773
    .line 774
    :goto_1e
    if-eqz v56, :cond_28

    .line 775
    .line 776
    if-eqz v16, :cond_28

    .line 777
    .line 778
    :goto_1f
    goto/16 :goto_e

    .line 779
    .line 780
    :cond_28
    iget-object v12, v3, LB/j;->a:LB/c;

    .line 781
    .line 782
    iget-object v14, v3, LB/j;->b:Lt/h;

    .line 783
    .line 784
    iget-object v15, v3, LB/j;->f:[Lo/n;

    .line 785
    .line 786
    aget-object v31, v15, v2

    .line 787
    .line 788
    iget-object v2, v3, LB/j;->i:Ljava/util/List;

    .line 789
    .line 790
    iget-object v15, v3, LB/j;->q:LO/t;

    .line 791
    .line 792
    invoke-interface {v15}, LO/t;->n()I

    .line 793
    .line 794
    .line 795
    move-result v38

    .line 796
    iget-object v15, v3, LB/j;->q:LO/t;

    .line 797
    .line 798
    invoke-interface {v15}, LO/t;->q()Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v39

    .line 802
    iget-boolean v15, v3, LB/j;->l:Z

    .line 803
    .line 804
    move-object/from16 v37, v2

    .line 805
    .line 806
    iget-object v2, v3, LB/j;->d:LA/c;

    .line 807
    .line 808
    if-nez v6, :cond_29

    .line 809
    .line 810
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 811
    .line 812
    .line 813
    move-object/from16 v28, v12

    .line 814
    .line 815
    move/from16 v50, v15

    .line 816
    .line 817
    const/4 v6, 0x0

    .line 818
    move-object/from16 v12, p1

    .line 819
    .line 820
    goto :goto_20

    .line 821
    :cond_29
    move-object/from16 v28, v12

    .line 822
    .line 823
    move/from16 v50, v15

    .line 824
    .line 825
    move-object/from16 v12, p1

    .line 826
    .line 827
    iget-object v15, v12, LA/c;->k:Ljava/lang/Object;

    .line 828
    .line 829
    check-cast v15, LB/d;

    .line 830
    .line 831
    invoke-virtual {v15, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v6

    .line 835
    check-cast v6, [B

    .line 836
    .line 837
    :goto_20
    if-nez v10, :cond_2a

    .line 838
    .line 839
    const/4 v10, 0x0

    .line 840
    goto :goto_21

    .line 841
    :cond_2a
    iget-object v12, v12, LA/c;->k:Ljava/lang/Object;

    .line 842
    .line 843
    check-cast v12, LB/d;

    .line 844
    .line 845
    invoke-virtual {v12, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v10

    .line 849
    check-cast v10, [B

    .line 850
    .line 851
    :goto_21
    iget-object v3, v3, LB/j;->k:Lw/j;

    .line 852
    .line 853
    sget-object v12, LB/l;->U:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 854
    .line 855
    sget-object v61, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 856
    .line 857
    iget-object v12, v7, LC/h;->j:Ljava/lang/String;

    .line 858
    .line 859
    move-object v15, v1

    .line 860
    iget-wide v0, v7, LC/h;->l:J

    .line 861
    .line 862
    invoke-static {v9, v12}, Lr/k;->u(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 863
    .line 864
    .line 865
    move-result-object v12

    .line 866
    move-wide/from16 v29, v0

    .line 867
    .line 868
    iget-wide v0, v7, LC/h;->r:J

    .line 869
    .line 870
    move-wide/from16 v62, v0

    .line 871
    .line 872
    iget-wide v0, v7, LC/h;->s:J

    .line 873
    .line 874
    if-eqz v16, :cond_2b

    .line 875
    .line 876
    const/16 v24, 0x8

    .line 877
    .line 878
    move/from16 v67, v24

    .line 879
    .line 880
    :goto_22
    move-wide/from16 v64, v0

    .line 881
    .line 882
    goto :goto_23

    .line 883
    :cond_2b
    const/16 v67, 0x0

    .line 884
    .line 885
    goto :goto_22

    .line 886
    :goto_23
    const-string v0, "The uri must be set."

    .line 887
    .line 888
    invoke-static {v12, v0}, Lr/k;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 889
    .line 890
    .line 891
    new-instance v57, Lt/k;

    .line 892
    .line 893
    const/16 v59, 0x1

    .line 894
    .line 895
    const/16 v60, 0x0

    .line 896
    .line 897
    const/16 v66, 0x0

    .line 898
    .line 899
    move-object/from16 v58, v12

    .line 900
    .line 901
    invoke-direct/range {v57 .. v67}, Lt/k;-><init>(Landroid/net/Uri;I[BLjava/util/Map;JJLjava/lang/String;I)V

    .line 902
    .line 903
    .line 904
    move-wide/from16 v32, v29

    .line 905
    .line 906
    move-object/from16 v30, v57

    .line 907
    .line 908
    move-wide/from16 v33, v32

    .line 909
    .line 910
    if-eqz v6, :cond_2c

    .line 911
    .line 912
    const/16 v32, 0x1

    .line 913
    .line 914
    goto :goto_24

    .line 915
    :cond_2c
    const/16 v32, 0x0

    .line 916
    .line 917
    :goto_24
    if-eqz v32, :cond_2d

    .line 918
    .line 919
    iget-object v1, v7, LC/h;->q:Ljava/lang/String;

    .line 920
    .line 921
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 922
    .line 923
    .line 924
    invoke-static {v1}, LB/l;->e(Ljava/lang/String;)[B

    .line 925
    .line 926
    .line 927
    move-result-object v1

    .line 928
    goto :goto_25

    .line 929
    :cond_2d
    const/4 v1, 0x0

    .line 930
    :goto_25
    if-eqz v6, :cond_2e

    .line 931
    .line 932
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 933
    .line 934
    .line 935
    new-instance v12, LB/a;

    .line 936
    .line 937
    invoke-direct {v12, v14, v6, v1}, LB/a;-><init>(Lt/h;[B[B)V

    .line 938
    .line 939
    .line 940
    move-object/from16 v29, v12

    .line 941
    .line 942
    goto :goto_26

    .line 943
    :cond_2e
    move-object/from16 v29, v14

    .line 944
    .line 945
    :goto_26
    iget-object v1, v7, LC/h;->k:LC/g;

    .line 946
    .line 947
    if-eqz v1, :cond_32

    .line 948
    .line 949
    if-eqz v10, :cond_2f

    .line 950
    .line 951
    const/4 v6, 0x1

    .line 952
    goto :goto_27

    .line 953
    :cond_2f
    const/4 v6, 0x0

    .line 954
    :goto_27
    if-eqz v6, :cond_30

    .line 955
    .line 956
    iget-object v12, v1, LC/h;->q:Ljava/lang/String;

    .line 957
    .line 958
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 959
    .line 960
    .line 961
    invoke-static {v12}, LB/l;->e(Ljava/lang/String;)[B

    .line 962
    .line 963
    .line 964
    move-result-object v12

    .line 965
    :goto_28
    move-object/from16 v24, v3

    .line 966
    .line 967
    goto :goto_29

    .line 968
    :cond_30
    const/4 v12, 0x0

    .line 969
    goto :goto_28

    .line 970
    :goto_29
    iget-object v3, v1, LC/h;->j:Ljava/lang/String;

    .line 971
    .line 972
    invoke-static {v9, v3}, Lr/k;->u(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 973
    .line 974
    .line 975
    move-result-object v3

    .line 976
    move-object v9, v5

    .line 977
    move/from16 p1, v6

    .line 978
    .line 979
    iget-wide v5, v1, LC/h;->r:J

    .line 980
    .line 981
    move-wide/from16 v62, v5

    .line 982
    .line 983
    iget-wide v5, v1, LC/h;->s:J

    .line 984
    .line 985
    invoke-static {v3, v0}, Lr/k;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    new-instance v57, Lt/k;

    .line 989
    .line 990
    const/16 v59, 0x1

    .line 991
    .line 992
    const/16 v60, 0x0

    .line 993
    .line 994
    const/16 v66, 0x0

    .line 995
    .line 996
    const/16 v67, 0x0

    .line 997
    .line 998
    move-object/from16 v58, v3

    .line 999
    .line 1000
    move-wide/from16 v64, v5

    .line 1001
    .line 1002
    invoke-direct/range {v57 .. v67}, Lt/k;-><init>(Landroid/net/Uri;I[BLjava/util/Map;JJLjava/lang/String;I)V

    .line 1003
    .line 1004
    .line 1005
    if-eqz v10, :cond_31

    .line 1006
    .line 1007
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1008
    .line 1009
    .line 1010
    new-instance v0, LB/a;

    .line 1011
    .line 1012
    invoke-direct {v0, v14, v10, v12}, LB/a;-><init>(Lt/h;[B[B)V

    .line 1013
    .line 1014
    .line 1015
    move-object v3, v0

    .line 1016
    goto :goto_2a

    .line 1017
    :cond_31
    move-object v3, v14

    .line 1018
    :goto_2a
    move/from16 v35, p1

    .line 1019
    .line 1020
    move-wide/from16 v0, v33

    .line 1021
    .line 1022
    move-object/from16 v33, v3

    .line 1023
    .line 1024
    move-object/from16 v3, v57

    .line 1025
    .line 1026
    goto :goto_2b

    .line 1027
    :cond_32
    move-object/from16 v24, v3

    .line 1028
    .line 1029
    move-object v9, v5

    .line 1030
    move-wide/from16 v0, v33

    .line 1031
    .line 1032
    const/4 v3, 0x0

    .line 1033
    const/16 v33, 0x0

    .line 1034
    .line 1035
    const/16 v35, 0x0

    .line 1036
    .line 1037
    :goto_2b
    add-long v40, v21, v19

    .line 1038
    .line 1039
    add-long v42, v40, v0

    .line 1040
    .line 1041
    iget v0, v8, LC/j;->j:I

    .line 1042
    .line 1043
    iget v1, v7, LC/h;->m:I

    .line 1044
    .line 1045
    add-int/2addr v0, v1

    .line 1046
    if-eqz v4, :cond_37

    .line 1047
    .line 1048
    iget-object v1, v4, LB/l;->z:Lt/k;

    .line 1049
    .line 1050
    if-eq v3, v1, :cond_34

    .line 1051
    .line 1052
    if-eqz v3, :cond_33

    .line 1053
    .line 1054
    if-eqz v1, :cond_33

    .line 1055
    .line 1056
    iget-object v5, v3, Lt/k;->a:Landroid/net/Uri;

    .line 1057
    .line 1058
    iget-object v6, v1, Lt/k;->a:Landroid/net/Uri;

    .line 1059
    .line 1060
    invoke-virtual {v5, v6}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 1061
    .line 1062
    .line 1063
    move-result v5

    .line 1064
    if-eqz v5, :cond_33

    .line 1065
    .line 1066
    iget-wide v5, v3, Lt/k;->e:J

    .line 1067
    .line 1068
    move-wide/from16 v19, v5

    .line 1069
    .line 1070
    iget-wide v5, v1, Lt/k;->e:J

    .line 1071
    .line 1072
    cmp-long v1, v19, v5

    .line 1073
    .line 1074
    if-nez v1, :cond_33

    .line 1075
    .line 1076
    goto :goto_2c

    .line 1077
    :cond_33
    const/4 v1, 0x0

    .line 1078
    goto :goto_2d

    .line 1079
    :cond_34
    :goto_2c
    const/4 v1, 0x1

    .line 1080
    :goto_2d
    iget-object v5, v4, LB/l;->v:Landroid/net/Uri;

    .line 1081
    .line 1082
    invoke-virtual {v11, v5}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 1083
    .line 1084
    .line 1085
    move-result v5

    .line 1086
    if-eqz v5, :cond_35

    .line 1087
    .line 1088
    iget-boolean v5, v4, LB/l;->Q:Z

    .line 1089
    .line 1090
    if-eqz v5, :cond_35

    .line 1091
    .line 1092
    const/4 v5, 0x1

    .line 1093
    goto :goto_2e

    .line 1094
    :cond_35
    const/4 v5, 0x0

    .line 1095
    :goto_2e
    iget-object v6, v4, LB/l;->H:Lh0/h;

    .line 1096
    .line 1097
    iget-object v8, v4, LB/l;->I:Lr/o;

    .line 1098
    .line 1099
    if-eqz v1, :cond_36

    .line 1100
    .line 1101
    if-eqz v5, :cond_36

    .line 1102
    .line 1103
    iget-boolean v1, v4, LB/l;->S:Z

    .line 1104
    .line 1105
    if-nez v1, :cond_36

    .line 1106
    .line 1107
    iget v1, v4, LB/l;->u:I

    .line 1108
    .line 1109
    if-ne v1, v0, :cond_36

    .line 1110
    .line 1111
    iget-object v1, v4, LB/l;->L:LB/b;

    .line 1112
    .line 1113
    goto :goto_2f

    .line 1114
    :cond_36
    const/4 v1, 0x0

    .line 1115
    :goto_2f
    move-object/from16 v53, v1

    .line 1116
    .line 1117
    :goto_30
    move-object/from16 v54, v6

    .line 1118
    .line 1119
    move-object/from16 v55, v8

    .line 1120
    .line 1121
    goto :goto_31

    .line 1122
    :cond_37
    new-instance v6, Lh0/h;

    .line 1123
    .line 1124
    const/4 v10, 0x0

    .line 1125
    invoke-direct {v6, v10}, Lh0/h;-><init>(LA0/a;)V

    .line 1126
    .line 1127
    .line 1128
    new-instance v8, Lr/o;

    .line 1129
    .line 1130
    const/16 v1, 0xa

    .line 1131
    .line 1132
    invoke-direct {v8, v1}, Lr/o;-><init>(I)V

    .line 1133
    .line 1134
    .line 1135
    move-object/from16 v53, v10

    .line 1136
    .line 1137
    goto :goto_30

    .line 1138
    :goto_31
    new-instance v27, LB/l;

    .line 1139
    .line 1140
    iget-wide v4, v9, LB/i;->b:J

    .line 1141
    .line 1142
    iget v1, v9, LB/i;->c:I

    .line 1143
    .line 1144
    const/16 v18, 0x1

    .line 1145
    .line 1146
    xor-int/lit8 v47, v16, 0x1

    .line 1147
    .line 1148
    iget-boolean v6, v7, LC/h;->t:Z

    .line 1149
    .line 1150
    iget-object v2, v2, LA/c;->k:Ljava/lang/Object;

    .line 1151
    .line 1152
    check-cast v2, Landroid/util/SparseArray;

    .line 1153
    .line 1154
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v8

    .line 1158
    check-cast v8, Lr/t;

    .line 1159
    .line 1160
    if-nez v8, :cond_38

    .line 1161
    .line 1162
    new-instance v8, Lr/t;

    .line 1163
    .line 1164
    const-wide v9, 0x7ffffffffffffffeL

    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    invoke-direct {v8, v9, v10}, Lr/t;-><init>(J)V

    .line 1170
    .line 1171
    .line 1172
    invoke-virtual {v2, v0, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 1173
    .line 1174
    .line 1175
    :cond_38
    move-object/from16 v51, v8

    .line 1176
    .line 1177
    iget-object v2, v7, LC/h;->o:Lo/k;

    .line 1178
    .line 1179
    move/from16 v48, v0

    .line 1180
    .line 1181
    move/from16 v46, v1

    .line 1182
    .line 1183
    move-object/from16 v52, v2

    .line 1184
    .line 1185
    move-object/from16 v34, v3

    .line 1186
    .line 1187
    move-wide/from16 v44, v4

    .line 1188
    .line 1189
    move/from16 v49, v6

    .line 1190
    .line 1191
    move-object/from16 v36, v11

    .line 1192
    .line 1193
    move-object/from16 v57, v24

    .line 1194
    .line 1195
    invoke-direct/range {v27 .. v57}, LB/l;-><init>(LB/c;Lt/h;Lt/k;Lo/n;ZLt/h;Lt/k;ZLandroid/net/Uri;Ljava/util/List;ILjava/lang/Object;JJJIZIZZLr/t;Lo/k;LB/b;Lh0/h;Lr/o;ZLw/j;)V

    .line 1196
    .line 1197
    .line 1198
    move-object/from16 v0, v27

    .line 1199
    .line 1200
    iput-object v0, v13, LB/f;->b:Ljava/lang/Object;

    .line 1201
    .line 1202
    :goto_32
    iget-boolean v0, v13, LB/f;->a:Z

    .line 1203
    .line 1204
    iget-object v1, v13, LB/f;->b:Ljava/lang/Object;

    .line 1205
    .line 1206
    check-cast v1, LM/f;

    .line 1207
    .line 1208
    iget-object v2, v13, LB/f;->c:Ljava/lang/Object;

    .line 1209
    .line 1210
    check-cast v2, Landroid/net/Uri;

    .line 1211
    .line 1212
    if-eqz v0, :cond_39

    .line 1213
    .line 1214
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    move-object/from16 v0, p0

    .line 1220
    .line 1221
    iput-wide v3, v0, LB/u;->Z:J

    .line 1222
    .line 1223
    const/4 v6, 0x1

    .line 1224
    iput-boolean v6, v0, LB/u;->c0:Z

    .line 1225
    .line 1226
    return v6

    .line 1227
    :cond_39
    move-object/from16 v0, p0

    .line 1228
    .line 1229
    const/4 v6, 0x1

    .line 1230
    if-nez v1, :cond_3b

    .line 1231
    .line 1232
    if-eqz v2, :cond_3a

    .line 1233
    .line 1234
    iget-object v1, v0, LB/u;->l:LA/c;

    .line 1235
    .line 1236
    iget-object v1, v1, LA/c;->k:Ljava/lang/Object;

    .line 1237
    .line 1238
    check-cast v1, LB/m;

    .line 1239
    .line 1240
    iget-object v1, v1, LB/m;->k:LC/c;

    .line 1241
    .line 1242
    iget-object v1, v1, LC/c;->m:Ljava/util/HashMap;

    .line 1243
    .line 1244
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v1

    .line 1248
    check-cast v1, LC/b;

    .line 1249
    .line 1250
    invoke-virtual {v1, v6}, LC/b;->d(Z)V

    .line 1251
    .line 1252
    .line 1253
    const/16 v23, 0x0

    .line 1254
    .line 1255
    return v23

    .line 1256
    :cond_3a
    const/16 v23, 0x0

    .line 1257
    .line 1258
    goto/16 :goto_35

    .line 1259
    .line 1260
    :cond_3b
    instance-of v2, v1, LB/l;

    .line 1261
    .line 1262
    if-eqz v2, :cond_3e

    .line 1263
    .line 1264
    move-object v2, v1

    .line 1265
    check-cast v2, LB/l;

    .line 1266
    .line 1267
    iput-object v2, v0, LB/u;->g0:LB/l;

    .line 1268
    .line 1269
    iget-object v3, v2, LM/f;->m:Lo/n;

    .line 1270
    .line 1271
    iput-object v3, v0, LB/u;->O:Lo/n;

    .line 1272
    .line 1273
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    iput-wide v3, v0, LB/u;->Z:J

    .line 1279
    .line 1280
    iget-object v3, v0, LB/u;->w:Ljava/util/ArrayList;

    .line 1281
    .line 1282
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1283
    .line 1284
    .line 1285
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v3

    .line 1289
    iget-object v4, v0, LB/u;->E:[LB/t;

    .line 1290
    .line 1291
    array-length v5, v4

    .line 1292
    const/4 v14, 0x0

    .line 1293
    :goto_33
    if-ge v14, v5, :cond_3c

    .line 1294
    .line 1295
    aget-object v6, v4, v14

    .line 1296
    .line 1297
    iget v7, v6, LL/b0;->q:I

    .line 1298
    .line 1299
    iget v6, v6, LL/b0;->p:I

    .line 1300
    .line 1301
    add-int/2addr v7, v6

    .line 1302
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v6

    .line 1306
    invoke-virtual {v3, v6}, LS0/C;->a(Ljava/lang/Object;)V

    .line 1307
    .line 1308
    .line 1309
    add-int/lit8 v14, v14, 0x1

    .line 1310
    .line 1311
    goto :goto_33

    .line 1312
    :cond_3c
    invoke-virtual {v3}, LS0/F;->f()LS0/Z;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v3

    .line 1316
    iput-object v0, v2, LB/l;->M:LB/u;

    .line 1317
    .line 1318
    iput-object v3, v2, LB/l;->R:LS0/I;

    .line 1319
    .line 1320
    iget-object v3, v0, LB/u;->E:[LB/t;

    .line 1321
    .line 1322
    array-length v4, v3

    .line 1323
    const/4 v5, 0x0

    .line 1324
    :goto_34
    if-ge v5, v4, :cond_3e

    .line 1325
    .line 1326
    aget-object v6, v3, v5

    .line 1327
    .line 1328
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1329
    .line 1330
    .line 1331
    iget v7, v2, LB/l;->t:I

    .line 1332
    .line 1333
    int-to-long v7, v7

    .line 1334
    iput-wide v7, v6, LL/b0;->C:J

    .line 1335
    .line 1336
    iget-boolean v7, v2, LB/l;->w:Z

    .line 1337
    .line 1338
    if-eqz v7, :cond_3d

    .line 1339
    .line 1340
    const/4 v12, 0x1

    .line 1341
    iput-boolean v12, v6, LL/b0;->G:Z

    .line 1342
    .line 1343
    :cond_3d
    add-int/lit8 v5, v5, 0x1

    .line 1344
    .line 1345
    goto :goto_34

    .line 1346
    :cond_3e
    iput-object v1, v0, LB/u;->D:LM/f;

    .line 1347
    .line 1348
    iget-object v2, v0, LB/u;->r:LB/k;

    .line 1349
    .line 1350
    iget v3, v1, LM/f;->l:I

    .line 1351
    .line 1352
    invoke-virtual {v2, v3}, LB/k;->H(I)I

    .line 1353
    .line 1354
    .line 1355
    move-result v2

    .line 1356
    invoke-virtual {v15, v1, v0, v2}, LP/p;->f(LP/l;LP/j;I)J

    .line 1357
    .line 1358
    .line 1359
    new-instance v4, LL/u;

    .line 1360
    .line 1361
    iget-object v2, v1, LM/f;->k:Lt/k;

    .line 1362
    .line 1363
    invoke-direct {v4, v2}, LL/u;-><init>(Lt/k;)V

    .line 1364
    .line 1365
    .line 1366
    iget v5, v1, LM/f;->l:I

    .line 1367
    .line 1368
    iget-object v7, v1, LM/f;->m:Lo/n;

    .line 1369
    .line 1370
    iget v8, v1, LM/f;->n:I

    .line 1371
    .line 1372
    iget-object v9, v1, LM/f;->o:Ljava/lang/Object;

    .line 1373
    .line 1374
    iget-wide v10, v1, LM/f;->p:J

    .line 1375
    .line 1376
    iget-wide v12, v1, LM/f;->q:J

    .line 1377
    .line 1378
    iget-object v3, v0, LB/u;->t:LA/f;

    .line 1379
    .line 1380
    iget v6, v0, LB/u;->k:I

    .line 1381
    .line 1382
    invoke-virtual/range {v3 .. v13}, LA/f;->h(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 1383
    .line 1384
    .line 1385
    const/16 v18, 0x1

    .line 1386
    .line 1387
    return v18

    .line 1388
    :goto_35
    return v23
.end method

.method public final p()J
    .locals 7

    .line 1
    iget-boolean v0, p0, LB/u;->c0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-virtual {p0}, LB/u;->B()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-wide v0, p0, LB/u;->Z:J

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    iget-wide v0, p0, LB/u;->Y:J

    .line 18
    .line 19
    invoke-virtual {p0}, LB/u;->z()LB/l;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-boolean v3, v2, LB/l;->Q:Z

    .line 24
    .line 25
    if-eqz v3, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget-object v2, p0, LB/u;->w:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x1

    .line 35
    if-le v3, v4, :cond_3

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    add-int/lit8 v3, v3, -0x2

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, LB/l;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    const/4 v2, 0x0

    .line 51
    :goto_0
    if-eqz v2, :cond_4

    .line 52
    .line 53
    iget-wide v2, v2, LM/f;->q:J

    .line 54
    .line 55
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    :cond_4
    iget-boolean v2, p0, LB/u;->L:Z

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-object v2, p0, LB/u;->E:[LB/t;

    .line 64
    .line 65
    array-length v3, v2

    .line 66
    const/4 v4, 0x0

    .line 67
    :goto_1
    if-ge v4, v3, :cond_5

    .line 68
    .line 69
    aget-object v5, v2, v4

    .line 70
    .line 71
    invoke-virtual {v5}, LL/b0;->l()J

    .line 72
    .line 73
    .line 74
    move-result-wide v5

    .line 75
    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    return-wide v0
.end method

.method public final r()V
    .locals 2

    .line 1
    iget-object v0, p0, LB/u;->A:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, LB/u;->y:LB/q;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final s(LT/C;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final v(J)V
    .locals 5

    .line 1
    iget-object v0, p0, LB/u;->s:LP/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LP/p;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_7

    .line 8
    .line 9
    invoke-virtual {p0}, LB/u;->B()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_4

    .line 16
    :cond_0
    invoke-virtual {v0}, LP/p;->d()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, LB/u;->m:LB/j;

    .line 21
    .line 22
    iget-object v3, p0, LB/u;->x:Ljava/util/List;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, LB/u;->D:LM/f;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, LB/u;->D:LM/f;

    .line 32
    .line 33
    iget-object v4, v2, LB/j;->n:LL/b;

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v2, v2, LB/j;->q:LO/t;

    .line 40
    .line 41
    invoke-interface {v2, p1, p2, v1, v3}, LO/t;->g(JLM/f;Ljava/util/List;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    :goto_0
    if-eqz p1, :cond_7

    .line 46
    .line 47
    invoke-virtual {v0}, LP/p;->b()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    :goto_1
    const/4 v1, 0x2

    .line 56
    if-lez v0, :cond_3

    .line 57
    .line 58
    add-int/lit8 v4, v0, -0x1

    .line 59
    .line 60
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, LB/l;

    .line 65
    .line 66
    invoke-virtual {v2, v4}, LB/j;->b(LB/l;)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-ne v4, v1, :cond_3

    .line 71
    .line 72
    add-int/lit8 v0, v0, -0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-ge v0, v4, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0, v0}, LB/u;->y(I)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-object v0, v2, LB/j;->n:LL/b;

    .line 85
    .line 86
    if-nez v0, :cond_6

    .line 87
    .line 88
    iget-object v0, v2, LB/j;->q:LO/t;

    .line 89
    .line 90
    invoke-interface {v0}, LO/t;->length()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-ge v0, v1, :cond_5

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_5
    iget-object v0, v2, LB/j;->q:LO/t;

    .line 98
    .line 99
    invoke-interface {v0, p1, p2, v3}, LO/t;->f(JLjava/util/List;)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    goto :goto_3

    .line 104
    :cond_6
    :goto_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    :goto_3
    iget-object p2, p0, LB/u;->w:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-ge p1, p2, :cond_7

    .line 115
    .line 116
    invoke-virtual {p0, p1}, LB/u;->y(I)V

    .line 117
    .line 118
    .line 119
    :cond_7
    :goto_4
    return-void
.end method

.method public final w([Lo/P;)LL/k0;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_1

    .line 5
    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    iget v3, v2, Lo/P;->a:I

    .line 9
    .line 10
    new-array v3, v3, [Lo/n;

    .line 11
    .line 12
    move v4, v0

    .line 13
    :goto_1
    iget v5, v2, Lo/P;->a:I

    .line 14
    .line 15
    if-ge v4, v5, :cond_0

    .line 16
    .line 17
    iget-object v5, v2, Lo/P;->d:[Lo/n;

    .line 18
    .line 19
    aget-object v5, v5, v4

    .line 20
    .line 21
    iget-object v6, p0, LB/u;->p:LA/j;

    .line 22
    .line 23
    invoke-interface {v6, v5}, LA/j;->a(Lo/n;)I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-virtual {v5}, Lo/n;->a()Lo/m;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    iput v6, v5, Lo/m;->K:I

    .line 32
    .line 33
    new-instance v6, Lo/n;

    .line 34
    .line 35
    invoke-direct {v6, v5}, Lo/n;-><init>(Lo/m;)V

    .line 36
    .line 37
    .line 38
    aput-object v6, v3, v4

    .line 39
    .line 40
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    new-instance v4, Lo/P;

    .line 44
    .line 45
    iget-object v2, v2, Lo/P;->b:Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v4, v2, v3}, Lo/P;-><init>(Ljava/lang/String;[Lo/n;)V

    .line 48
    .line 49
    .line 50
    aput-object v4, p1, v1

    .line 51
    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance v0, LL/k0;

    .line 56
    .line 57
    invoke-direct {v0, p1}, LL/k0;-><init>([Lo/P;)V

    .line 58
    .line 59
    .line 60
    return-object v0
.end method

.method public final y(I)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LB/u;->s:LP/p;

    .line 4
    .line 5
    invoke-virtual {v1}, LP/p;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    xor-int/2addr v1, v2

    .line 11
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 12
    .line 13
    .line 14
    move/from16 v1, p1

    .line 15
    .line 16
    :goto_0
    iget-object v3, v0, LB/u;->w:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, -0x1

    .line 24
    if-ge v1, v4, :cond_3

    .line 25
    .line 26
    move v4, v1

    .line 27
    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-ge v4, v7, :cond_1

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    check-cast v7, LB/l;

    .line 38
    .line 39
    iget-boolean v7, v7, LB/l;->w:Z

    .line 40
    .line 41
    if-eqz v7, :cond_0

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, LB/l;

    .line 52
    .line 53
    move v7, v5

    .line 54
    :goto_2
    iget-object v8, v0, LB/u;->E:[LB/t;

    .line 55
    .line 56
    array-length v8, v8

    .line 57
    if-ge v7, v8, :cond_4

    .line 58
    .line 59
    invoke-virtual {v4, v7}, LB/l;->f(I)I

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    iget-object v9, v0, LB/u;->E:[LB/t;

    .line 64
    .line 65
    aget-object v9, v9, v7

    .line 66
    .line 67
    invoke-virtual {v9}, LL/b0;->n()I

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    if-le v9, v8, :cond_2

    .line 72
    .line 73
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    move v1, v6

    .line 80
    :cond_4
    if-ne v1, v6, :cond_5

    .line 81
    .line 82
    return-void

    .line 83
    :cond_5
    invoke-virtual {v0}, LB/u;->z()LB/l;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    iget-wide v6, v4, LM/f;->q:J

    .line 88
    .line 89
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    check-cast v4, LB/l;

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    invoke-static {v3, v1, v8}, Lr/w;->O(Ljava/util/ArrayList;II)V

    .line 100
    .line 101
    .line 102
    move v1, v5

    .line 103
    :goto_4
    iget-object v8, v0, LB/u;->E:[LB/t;

    .line 104
    .line 105
    array-length v8, v8

    .line 106
    if-ge v1, v8, :cond_6

    .line 107
    .line 108
    invoke-virtual {v4, v1}, LB/l;->f(I)I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    iget-object v9, v0, LB/u;->E:[LB/t;

    .line 113
    .line 114
    aget-object v9, v9, v1

    .line 115
    .line 116
    invoke-virtual {v9, v8}, LL/b0;->i(I)V

    .line 117
    .line 118
    .line 119
    add-int/lit8 v1, v1, 0x1

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_7

    .line 127
    .line 128
    iget-wide v1, v0, LB/u;->Y:J

    .line 129
    .line 130
    iput-wide v1, v0, LB/u;->Z:J

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    invoke-static {v3}, LS0/r;->j(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, LB/l;

    .line 138
    .line 139
    iput-boolean v2, v1, LB/l;->S:Z

    .line 140
    .line 141
    :goto_5
    iput-boolean v5, v0, LB/u;->c0:Z

    .line 142
    .line 143
    iget v10, v0, LB/u;->J:I

    .line 144
    .line 145
    iget-wide v1, v4, LM/f;->p:J

    .line 146
    .line 147
    new-instance v8, LI/g;

    .line 148
    .line 149
    invoke-static {v1, v2}, Lr/w;->V(J)J

    .line 150
    .line 151
    .line 152
    move-result-wide v14

    .line 153
    invoke-static {v6, v7}, Lr/w;->V(J)J

    .line 154
    .line 155
    .line 156
    move-result-wide v16

    .line 157
    const/4 v9, 0x1

    .line 158
    const/4 v11, 0x0

    .line 159
    const/4 v12, 0x3

    .line 160
    const/4 v13, 0x0

    .line 161
    invoke-direct/range {v8 .. v17}, LI/g;-><init>(IILo/n;ILjava/lang/Object;JJ)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v0, LB/u;->t:LA/f;

    .line 165
    .line 166
    iget-object v2, v1, LA/f;->b:LL/C;

    .line 167
    .line 168
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    new-instance v3, LL/E;

    .line 172
    .line 173
    const/4 v4, 0x3

    .line 174
    invoke-direct {v3, v1, v2, v8, v4}, LL/E;-><init>(LA/f;Ljava/lang/Object;LI/g;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, v3}, LA/f;->a(Lr/c;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public final z()LB/l;
    .locals 2

    .line 1
    iget-object v0, p0, LB/u;->w:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LB/l;

    .line 14
    .line 15
    return-object v0
.end method
