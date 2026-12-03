.class public final Lv/O;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:[LL/c0;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Lv/P;

.field public h:Z

.field public final i:[Z

.field public final j:[Lv/f;

.field public final k:LO/w;

.field public final l:Lv/a0;

.field public m:Lv/O;

.field public n:LL/k0;

.field public o:LO/x;

.field public p:J


# direct methods
.method public constructor <init>([Lv/f;JLO/w;LP/e;Lv/a0;Lv/P;LO/x;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/O;->j:[Lv/f;

    .line 5
    .line 6
    iput-wide p2, p0, Lv/O;->p:J

    .line 7
    .line 8
    iput-object p4, p0, Lv/O;->k:LO/w;

    .line 9
    .line 10
    iput-object p6, p0, Lv/O;->l:Lv/a0;

    .line 11
    .line 12
    iget-object p2, p7, Lv/P;->a:LL/C;

    .line 13
    .line 14
    iget-object p3, p2, LL/C;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p3, p0, Lv/O;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p7, p0, Lv/O;->g:Lv/P;

    .line 19
    .line 20
    sget-object p3, LL/k0;->d:LL/k0;

    .line 21
    .line 22
    iput-object p3, p0, Lv/O;->n:LL/k0;

    .line 23
    .line 24
    iput-object p8, p0, Lv/O;->o:LO/x;

    .line 25
    .line 26
    array-length p3, p1

    .line 27
    new-array p3, p3, [LL/c0;

    .line 28
    .line 29
    iput-object p3, p0, Lv/O;->c:[LL/c0;

    .line 30
    .line 31
    array-length p1, p1

    .line 32
    new-array p1, p1, [Z

    .line 33
    .line 34
    iput-object p1, p0, Lv/O;->i:[Z

    .line 35
    .line 36
    iget-wide p3, p7, Lv/P;->b:J

    .line 37
    .line 38
    iget-wide v5, p7, Lv/P;->d:J

    .line 39
    .line 40
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    iget-object p1, p2, LL/C;->a:Ljava/lang/Object;

    .line 44
    .line 45
    sget p7, Lv/f0;->k:I

    .line 46
    .line 47
    check-cast p1, Landroid/util/Pair;

    .line 48
    .line 49
    iget-object p7, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-virtual {p2, p1}, LL/C;->a(Ljava/lang/Object;)LL/C;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object p2, p6, Lv/a0;->d:Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-virtual {p2, p7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Lv/Z;

    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iget-object p7, p6, Lv/a0;->g:Ljava/util/HashSet;

    .line 69
    .line 70
    invoke-virtual {p7, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    iget-object p7, p6, Lv/a0;->f:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {p7, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p7

    .line 79
    check-cast p7, Lv/Y;

    .line 80
    .line 81
    if-eqz p7, :cond_0

    .line 82
    .line 83
    iget-object p8, p7, Lv/Y;->a:LL/a;

    .line 84
    .line 85
    iget-object p7, p7, Lv/Y;->b:Lv/T;

    .line 86
    .line 87
    invoke-virtual {p8, p7}, LL/a;->f(LL/D;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    iget-object p7, p2, Lv/Z;->c:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {p7, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    iget-object p7, p2, Lv/Z;->a:LL/y;

    .line 96
    .line 97
    invoke-virtual {p7, p1, p5, p3, p4}, LL/y;->F(LL/C;LP/e;J)LL/v;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iget-object p1, p6, Lv/a0;->c:Ljava/util/IdentityHashMap;

    .line 102
    .line 103
    invoke-virtual {p1, v1, p2}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p6}, Lv/a0;->c()V

    .line 107
    .line 108
    .line 109
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    cmp-long p1, v5, p1

    .line 115
    .line 116
    if-eqz p1, :cond_1

    .line 117
    .line 118
    new-instance v0, LL/d;

    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    const-wide/16 v3, 0x0

    .line 122
    .line 123
    invoke-direct/range {v0 .. v6}, LL/d;-><init>(LL/A;ZJJ)V

    .line 124
    .line 125
    .line 126
    move-object v1, v0

    .line 127
    :cond_1
    iput-object v1, p0, Lv/O;->a:Ljava/lang/Object;

    .line 128
    .line 129
    return-void
.end method


# virtual methods
.method public final a(LO/x;JZ[Z)J
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    iget v4, v1, LO/x;->a:I

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    if-ge v3, v4, :cond_1

    .line 11
    .line 12
    if-nez p4, :cond_0

    .line 13
    .line 14
    iget-object v4, v0, Lv/O;->o:LO/x;

    .line 15
    .line 16
    invoke-virtual {v1, v4, v3}, LO/x;->a(LO/x;I)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    move v5, v2

    .line 24
    :goto_1
    iget-object v4, v0, Lv/O;->i:[Z

    .line 25
    .line 26
    aput-boolean v5, v4, v3

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v3, v2

    .line 32
    :goto_2
    iget-object v4, v0, Lv/O;->j:[Lv/f;

    .line 33
    .line 34
    array-length v6, v4

    .line 35
    const/4 v7, -0x2

    .line 36
    iget-object v8, v0, Lv/O;->c:[LL/c0;

    .line 37
    .line 38
    if-ge v3, v6, :cond_3

    .line 39
    .line 40
    aget-object v4, v4, v3

    .line 41
    .line 42
    iget v4, v4, Lv/f;->k:I

    .line 43
    .line 44
    if-ne v4, v7, :cond_2

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    aput-object v4, v8, v3

    .line 48
    .line 49
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    invoke-virtual {v0}, Lv/O;->b()V

    .line 53
    .line 54
    .line 55
    iput-object v1, v0, Lv/O;->o:LO/x;

    .line 56
    .line 57
    invoke-virtual {v0}, Lv/O;->c()V

    .line 58
    .line 59
    .line 60
    iget-object v10, v1, LO/x;->c:[LO/t;

    .line 61
    .line 62
    iget-object v11, v0, Lv/O;->i:[Z

    .line 63
    .line 64
    iget-object v12, v0, Lv/O;->c:[LL/c0;

    .line 65
    .line 66
    iget-object v9, v0, Lv/O;->a:Ljava/lang/Object;

    .line 67
    .line 68
    move-wide/from16 v14, p2

    .line 69
    .line 70
    move-object/from16 v13, p5

    .line 71
    .line 72
    invoke-interface/range {v9 .. v15}, LL/A;->i([LO/t;[Z[LL/c0;[ZJ)J

    .line 73
    .line 74
    .line 75
    move-result-wide v9

    .line 76
    move v3, v2

    .line 77
    :goto_3
    array-length v6, v4

    .line 78
    if-ge v3, v6, :cond_5

    .line 79
    .line 80
    aget-object v6, v4, v3

    .line 81
    .line 82
    iget v6, v6, Lv/f;->k:I

    .line 83
    .line 84
    if-ne v6, v7, :cond_4

    .line 85
    .line 86
    iget-object v6, v0, Lv/O;->o:LO/x;

    .line 87
    .line 88
    invoke-virtual {v6, v3}, LO/x;->b(I)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    new-instance v6, LL/r;

    .line 95
    .line 96
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    aput-object v6, v8, v3

    .line 100
    .line 101
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    iput-boolean v2, v0, Lv/O;->f:Z

    .line 105
    .line 106
    move v3, v2

    .line 107
    :goto_4
    array-length v6, v8

    .line 108
    if-ge v3, v6, :cond_9

    .line 109
    .line 110
    aget-object v6, v8, v3

    .line 111
    .line 112
    if-eqz v6, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1, v3}, LO/x;->b(I)Z

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 119
    .line 120
    .line 121
    aget-object v6, v4, v3

    .line 122
    .line 123
    iget v6, v6, Lv/f;->k:I

    .line 124
    .line 125
    if-eq v6, v7, :cond_8

    .line 126
    .line 127
    iput-boolean v5, v0, Lv/O;->f:Z

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_6
    iget-object v6, v1, LO/x;->c:[LO/t;

    .line 131
    .line 132
    aget-object v6, v6, v3

    .line 133
    .line 134
    if-nez v6, :cond_7

    .line 135
    .line 136
    move v6, v5

    .line 137
    goto :goto_5

    .line 138
    :cond_7
    move v6, v2

    .line 139
    :goto_5
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 140
    .line 141
    .line 142
    :cond_8
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_9
    return-wide v9
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lv/O;->m:Lv/O;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, Lv/O;->o:LO/x;

    .line 7
    .line 8
    iget v2, v1, LO/x;->a:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LO/x;->b(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lv/O;->o:LO/x;

    .line 17
    .line 18
    iget-object v2, v2, LO/x;->c:[LO/t;

    .line 19
    .line 20
    aget-object v2, v2, v0

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, LO/t;->j()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lv/O;->m:Lv/O;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, Lv/O;->o:LO/x;

    .line 7
    .line 8
    iget v2, v1, LO/x;->a:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LO/x;->b(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lv/O;->o:LO/x;

    .line 17
    .line 18
    iget-object v2, v2, LO/x;->c:[LO/t;

    .line 19
    .line 20
    aget-object v2, v2, v0

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, LO/t;->d()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final d()J
    .locals 5

    .line 1
    iget-boolean v0, p0, Lv/O;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lv/O;->g:Lv/P;

    .line 6
    .line 7
    iget-wide v0, v0, Lv/P;->b:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, Lv/O;->f:Z

    .line 11
    .line 12
    const-wide/high16 v1, -0x8000000000000000L

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lv/O;->a:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-interface {v0}, LL/e0;->p()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-wide v3, v1

    .line 24
    :goto_0
    cmp-long v0, v3, v1

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lv/O;->g:Lv/P;

    .line 29
    .line 30
    iget-wide v0, v0, Lv/P;->e:J

    .line 31
    .line 32
    return-wide v0

    .line 33
    :cond_2
    return-wide v3
.end method

.method public final e()J
    .locals 4

    .line 1
    iget-object v0, p0, Lv/O;->g:Lv/P;

    .line 2
    .line 3
    iget-wide v0, v0, Lv/P;->b:J

    .line 4
    .line 5
    iget-wide v2, p0, Lv/O;->p:J

    .line 6
    .line 7
    add-long/2addr v0, v2

    .line 8
    return-wide v0
.end method

.method public final f(FLo/O;Z)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lv/O;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, Lv/O;->a:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-interface {v0}, LL/A;->n()LL/k0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lv/O;->n:LL/k0;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2, p3}, Lv/O;->j(FLo/O;Z)LO/x;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object p1, p0, Lv/O;->g:Lv/P;

    .line 17
    .line 18
    iget-wide p2, p1, Lv/P;->b:J

    .line 19
    .line 20
    iget-wide v0, p1, Lv/P;->e:J

    .line 21
    .line 22
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long p1, v0, v3

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    cmp-long p1, p2, v0

    .line 32
    .line 33
    if-ltz p1, :cond_0

    .line 34
    .line 35
    const-wide/16 p1, 0x1

    .line 36
    .line 37
    sub-long/2addr v0, p1

    .line 38
    const-wide/16 p1, 0x0

    .line 39
    .line 40
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide p2

    .line 44
    :cond_0
    move-wide v3, p2

    .line 45
    iget-object p1, p0, Lv/O;->j:[Lv/f;

    .line 46
    .line 47
    array-length p1, p1

    .line 48
    new-array v6, p1, [Z

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    move-object v1, p0

    .line 52
    invoke-virtual/range {v1 .. v6}, Lv/O;->a(LO/x;JZ[Z)J

    .line 53
    .line 54
    .line 55
    move-result-wide p1

    .line 56
    iget-wide v2, v1, Lv/O;->p:J

    .line 57
    .line 58
    iget-object p3, v1, Lv/O;->g:Lv/P;

    .line 59
    .line 60
    iget-wide v4, p3, Lv/P;->b:J

    .line 61
    .line 62
    sub-long/2addr v4, p1

    .line 63
    add-long/2addr v4, v2

    .line 64
    iput-wide v4, v1, Lv/O;->p:J

    .line 65
    .line 66
    invoke-virtual {p3, p1, p2}, Lv/P;->b(J)Lv/P;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, v1, Lv/O;->g:Lv/P;

    .line 71
    .line 72
    return-void
.end method

.method public final g()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lv/O;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lv/O;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lv/O;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v0}, LL/e0;->p()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/high16 v2, -0x8000000000000000L

    .line 16
    .line 17
    cmp-long v0, v0, v2

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final h()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lv/O;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lv/O;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lv/O;->d()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-object v2, p0, Lv/O;->g:Lv/P;

    .line 16
    .line 17
    iget-wide v2, v2, Lv/P;->b:J

    .line 18
    .line 19
    sub-long/2addr v0, v2

    .line 20
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    cmp-long v0, v0, v2

    .line 26
    .line 27
    if-ltz v0, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public final i()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lv/O;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/O;->a:Ljava/lang/Object;

    .line 5
    .line 6
    :try_start_0
    instance-of v1, v0, LL/d;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    iget-object v2, p0, Lv/O;->l:Lv/a0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    :try_start_1
    check-cast v0, LL/d;

    .line 13
    .line 14
    iget-object v0, v0, LL/d;->j:LL/A;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lv/a0;->f(LL/A;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v2, v0}, Lv/a0;->f(LL/A;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :goto_0
    const-string v1, "MediaPeriodHolder"

    .line 27
    .line 28
    const-string v2, "Period release failed."

    .line 29
    .line 30
    invoke-static {v1, v2, v0}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final j(FLo/O;Z)LO/x;
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lv/O;->k:LO/w;

    .line 4
    .line 5
    iget-object v2, v1, Lv/O;->j:[Lv/f;

    .line 6
    .line 7
    iget-object v3, v1, Lv/O;->n:LL/k0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    array-length v4, v2

    .line 13
    const/4 v5, 0x1

    .line 14
    add-int/2addr v4, v5

    .line 15
    new-array v4, v4, [I

    .line 16
    .line 17
    array-length v6, v2

    .line 18
    add-int/2addr v6, v5

    .line 19
    new-array v7, v6, [[Lo/P;

    .line 20
    .line 21
    array-length v8, v2

    .line 22
    add-int/2addr v8, v5

    .line 23
    new-array v13, v8, [[[I

    .line 24
    .line 25
    const/4 v9, 0x0

    .line 26
    :goto_0
    if-ge v9, v6, :cond_0

    .line 27
    .line 28
    iget v10, v3, LL/k0;->a:I

    .line 29
    .line 30
    new-array v11, v10, [Lo/P;

    .line 31
    .line 32
    aput-object v11, v7, v9

    .line 33
    .line 34
    new-array v10, v10, [[I

    .line 35
    .line 36
    aput-object v10, v13, v9

    .line 37
    .line 38
    add-int/lit8 v9, v9, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    array-length v6, v2

    .line 42
    new-array v12, v6, [I

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    :goto_1
    if-ge v9, v6, :cond_1

    .line 46
    .line 47
    aget-object v10, v2, v9

    .line 48
    .line 49
    invoke-virtual {v10}, Lv/f;->C()I

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    aput v10, v12, v9

    .line 54
    .line 55
    add-int/lit8 v9, v9, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v6, 0x0

    .line 59
    :goto_2
    iget v9, v3, LL/k0;->a:I

    .line 60
    .line 61
    const/4 v15, 0x5

    .line 62
    if-ge v6, v9, :cond_a

    .line 63
    .line 64
    invoke-virtual {v3, v6}, LL/k0;->a(I)Lo/P;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    iget v10, v9, Lo/P;->c:I

    .line 69
    .line 70
    if-ne v10, v15, :cond_2

    .line 71
    .line 72
    move v10, v5

    .line 73
    goto :goto_3

    .line 74
    :cond_2
    const/4 v10, 0x0

    .line 75
    :goto_3
    array-length v11, v2

    .line 76
    move/from16 v16, v5

    .line 77
    .line 78
    const/16 p2, 0x0

    .line 79
    .line 80
    const/4 v14, 0x0

    .line 81
    const/4 v15, 0x0

    .line 82
    :goto_4
    array-length v8, v2

    .line 83
    if-ge v14, v8, :cond_7

    .line 84
    .line 85
    aget-object v8, v2, v14

    .line 86
    .line 87
    move-object/from16 v18, v0

    .line 88
    .line 89
    move-object/from16 v19, v3

    .line 90
    .line 91
    move/from16 v17, v5

    .line 92
    .line 93
    move/from16 v0, p2

    .line 94
    .line 95
    move v5, v0

    .line 96
    :goto_5
    iget v3, v9, Lo/P;->a:I

    .line 97
    .line 98
    if-ge v5, v3, :cond_3

    .line 99
    .line 100
    iget-object v3, v9, Lo/P;->d:[Lo/n;

    .line 101
    .line 102
    aget-object v3, v3, v5

    .line 103
    .line 104
    invoke-virtual {v8, v3}, Lv/f;->B(Lo/n;)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    and-int/lit8 v3, v3, 0x7

    .line 109
    .line 110
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    add-int/lit8 v5, v5, 0x1

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_3
    aget v3, v4, v14

    .line 118
    .line 119
    if-nez v3, :cond_4

    .line 120
    .line 121
    move/from16 v3, v17

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_4
    move/from16 v3, p2

    .line 125
    .line 126
    :goto_6
    if-gt v0, v15, :cond_5

    .line 127
    .line 128
    if-ne v0, v15, :cond_6

    .line 129
    .line 130
    if-eqz v10, :cond_6

    .line 131
    .line 132
    if-nez v16, :cond_6

    .line 133
    .line 134
    if-eqz v3, :cond_6

    .line 135
    .line 136
    :cond_5
    move v15, v0

    .line 137
    move/from16 v16, v3

    .line 138
    .line 139
    move v11, v14

    .line 140
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 141
    .line 142
    move/from16 v5, v17

    .line 143
    .line 144
    move-object/from16 v0, v18

    .line 145
    .line 146
    move-object/from16 v3, v19

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_7
    move-object/from16 v18, v0

    .line 150
    .line 151
    move-object/from16 v19, v3

    .line 152
    .line 153
    move/from16 v17, v5

    .line 154
    .line 155
    array-length v0, v2

    .line 156
    if-ne v11, v0, :cond_8

    .line 157
    .line 158
    iget v0, v9, Lo/P;->a:I

    .line 159
    .line 160
    new-array v0, v0, [I

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_8
    aget-object v0, v2, v11

    .line 164
    .line 165
    iget v3, v9, Lo/P;->a:I

    .line 166
    .line 167
    new-array v3, v3, [I

    .line 168
    .line 169
    move/from16 v5, p2

    .line 170
    .line 171
    :goto_7
    iget v8, v9, Lo/P;->a:I

    .line 172
    .line 173
    if-ge v5, v8, :cond_9

    .line 174
    .line 175
    iget-object v8, v9, Lo/P;->d:[Lo/n;

    .line 176
    .line 177
    aget-object v8, v8, v5

    .line 178
    .line 179
    invoke-virtual {v0, v8}, Lv/f;->B(Lo/n;)I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    aput v8, v3, v5

    .line 184
    .line 185
    add-int/lit8 v5, v5, 0x1

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_9
    move-object v0, v3

    .line 189
    :goto_8
    aget v3, v4, v11

    .line 190
    .line 191
    aget-object v5, v7, v11

    .line 192
    .line 193
    aput-object v9, v5, v3

    .line 194
    .line 195
    aget-object v5, v13, v11

    .line 196
    .line 197
    aput-object v0, v5, v3

    .line 198
    .line 199
    add-int/lit8 v3, v3, 0x1

    .line 200
    .line 201
    aput v3, v4, v11

    .line 202
    .line 203
    add-int/lit8 v6, v6, 0x1

    .line 204
    .line 205
    move/from16 v5, v17

    .line 206
    .line 207
    move-object/from16 v0, v18

    .line 208
    .line 209
    move-object/from16 v3, v19

    .line 210
    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :cond_a
    move-object/from16 v18, v0

    .line 214
    .line 215
    move/from16 v17, v5

    .line 216
    .line 217
    const/16 p2, 0x0

    .line 218
    .line 219
    array-length v0, v2

    .line 220
    new-array v11, v0, [LL/k0;

    .line 221
    .line 222
    array-length v0, v2

    .line 223
    new-array v0, v0, [Ljava/lang/String;

    .line 224
    .line 225
    array-length v3, v2

    .line 226
    new-array v10, v3, [I

    .line 227
    .line 228
    move/from16 v3, p2

    .line 229
    .line 230
    :goto_9
    array-length v5, v2

    .line 231
    if-ge v3, v5, :cond_b

    .line 232
    .line 233
    aget v5, v4, v3

    .line 234
    .line 235
    new-instance v6, LL/k0;

    .line 236
    .line 237
    aget-object v8, v7, v3

    .line 238
    .line 239
    invoke-static {v5, v8}, Lr/w;->L(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    check-cast v8, [Lo/P;

    .line 244
    .line 245
    invoke-direct {v6, v8}, LL/k0;-><init>([Lo/P;)V

    .line 246
    .line 247
    .line 248
    aput-object v6, v11, v3

    .line 249
    .line 250
    aget-object v6, v13, v3

    .line 251
    .line 252
    invoke-static {v5, v6}, Lr/w;->L(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    check-cast v5, [[I

    .line 257
    .line 258
    aput-object v5, v13, v3

    .line 259
    .line 260
    aget-object v5, v2, v3

    .line 261
    .line 262
    invoke-virtual {v5}, Lv/f;->j()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    aput-object v5, v0, v3

    .line 267
    .line 268
    aget-object v5, v2, v3

    .line 269
    .line 270
    iget v5, v5, Lv/f;->k:I

    .line 271
    .line 272
    aput v5, v10, v3

    .line 273
    .line 274
    add-int/lit8 v3, v3, 0x1

    .line 275
    .line 276
    goto :goto_9

    .line 277
    :cond_b
    array-length v0, v2

    .line 278
    aget v0, v4, v0

    .line 279
    .line 280
    new-instance v14, LL/k0;

    .line 281
    .line 282
    array-length v2, v2

    .line 283
    aget-object v2, v7, v2

    .line 284
    .line 285
    invoke-static {v0, v2}, Lr/w;->L(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, [Lo/P;

    .line 290
    .line 291
    invoke-direct {v14, v0}, LL/k0;-><init>([Lo/P;)V

    .line 292
    .line 293
    .line 294
    new-instance v9, LO/v;

    .line 295
    .line 296
    invoke-direct/range {v9 .. v14}, LO/v;-><init>([I[LL/k0;[I[[[ILL/k0;)V

    .line 297
    .line 298
    .line 299
    move-object/from16 v0, v18

    .line 300
    .line 301
    check-cast v0, LO/r;

    .line 302
    .line 303
    iget-object v2, v0, LO/r;->c:Ljava/lang/Object;

    .line 304
    .line 305
    monitor-enter v2

    .line 306
    :try_start_0
    iget-object v3, v0, LO/r;->f:LO/j;

    .line 307
    .line 308
    iget-boolean v4, v3, LO/j;->v:Z

    .line 309
    .line 310
    if-eqz v4, :cond_d

    .line 311
    .line 312
    sget v4, Lr/w;->a:I

    .line 313
    .line 314
    const/16 v5, 0x20

    .line 315
    .line 316
    if-lt v4, v5, :cond_d

    .line 317
    .line 318
    iget-object v4, v0, LO/r;->g:LO/m;

    .line 319
    .line 320
    if-eqz v4, :cond_d

    .line 321
    .line 322
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    invoke-static {v5}, Lr/k;->h(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    iget-object v6, v4, LO/m;->d:LO/l;

    .line 330
    .line 331
    if-nez v6, :cond_d

    .line 332
    .line 333
    iget-object v6, v4, LO/m;->c:Landroid/os/Handler;

    .line 334
    .line 335
    if-eqz v6, :cond_c

    .line 336
    .line 337
    goto :goto_a

    .line 338
    :cond_c
    new-instance v6, LO/l;

    .line 339
    .line 340
    invoke-direct {v6, v0}, LO/l;-><init>(LO/r;)V

    .line 341
    .line 342
    .line 343
    iput-object v6, v4, LO/m;->d:LO/l;

    .line 344
    .line 345
    new-instance v6, Landroid/os/Handler;

    .line 346
    .line 347
    invoke-direct {v6, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 348
    .line 349
    .line 350
    iput-object v6, v4, LO/m;->c:Landroid/os/Handler;

    .line 351
    .line 352
    iget-object v5, v4, LO/m;->a:Landroid/media/Spatializer;

    .line 353
    .line 354
    new-instance v7, Lx/t;

    .line 355
    .line 356
    invoke-direct {v7, v6}, Lx/t;-><init>(Landroid/os/Handler;)V

    .line 357
    .line 358
    .line 359
    iget-object v4, v4, LO/m;->d:LO/l;

    .line 360
    .line 361
    invoke-static {v5, v7, v4}, LO/k;->e(Landroid/media/Spatializer;Lx/t;LO/l;)V

    .line 362
    .line 363
    .line 364
    goto :goto_a

    .line 365
    :catchall_0
    move-exception v0

    .line 366
    goto/16 :goto_4a

    .line 367
    .line 368
    :cond_d
    :goto_a
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 369
    iget v2, v9, LO/v;->a:I

    .line 370
    .line 371
    new-array v4, v2, [LO/s;

    .line 372
    .line 373
    iget-object v5, v3, Lo/T;->m:Lo/Q;

    .line 374
    .line 375
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 376
    .line 377
    .line 378
    new-instance v5, LL/F;

    .line 379
    .line 380
    move/from16 v6, v17

    .line 381
    .line 382
    invoke-direct {v5, v6, v3, v12}, LL/F;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    new-instance v6, LH/k;

    .line 386
    .line 387
    invoke-direct {v6, v15}, LH/k;-><init>(I)V

    .line 388
    .line 389
    .line 390
    const/4 v7, 0x2

    .line 391
    invoke-static {v7, v9, v13, v5, v6}, LO/r;->e(ILO/v;[[[ILO/o;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    const/4 v6, 0x3

    .line 396
    const/4 v8, 0x4

    .line 397
    if-nez v5, :cond_e

    .line 398
    .line 399
    new-instance v15, LE/w;

    .line 400
    .line 401
    invoke-direct {v15, v3, v6}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 402
    .line 403
    .line 404
    const/16 v16, 0x0

    .line 405
    .line 406
    new-instance v14, LH/k;

    .line 407
    .line 408
    invoke-direct {v14, v6}, LH/k;-><init>(I)V

    .line 409
    .line 410
    .line 411
    invoke-static {v8, v9, v13, v15, v14}, LO/r;->e(ILO/v;[[[ILO/o;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 412
    .line 413
    .line 414
    move-result-object v14

    .line 415
    goto :goto_b

    .line 416
    :cond_e
    const/16 v16, 0x0

    .line 417
    .line 418
    move-object/from16 v14, v16

    .line 419
    .line 420
    :goto_b
    if-eqz v14, :cond_f

    .line 421
    .line 422
    iget-object v5, v14, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v5, Ljava/lang/Integer;

    .line 425
    .line 426
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    iget-object v14, v14, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v14, LO/s;

    .line 433
    .line 434
    aput-object v14, v4, v5

    .line 435
    .line 436
    goto :goto_c

    .line 437
    :cond_f
    if-eqz v5, :cond_10

    .line 438
    .line 439
    iget-object v14, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 440
    .line 441
    check-cast v14, Ljava/lang/Integer;

    .line 442
    .line 443
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 444
    .line 445
    .line 446
    move-result v14

    .line 447
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 448
    .line 449
    check-cast v5, LO/s;

    .line 450
    .line 451
    aput-object v5, v4, v14

    .line 452
    .line 453
    :cond_10
    :goto_c
    move/from16 v5, p2

    .line 454
    .line 455
    :goto_d
    iget v14, v9, LO/v;->a:I

    .line 456
    .line 457
    if-ge v5, v14, :cond_12

    .line 458
    .line 459
    aget v14, v10, v5

    .line 460
    .line 461
    if-ne v7, v14, :cond_11

    .line 462
    .line 463
    aget-object v14, v11, v5

    .line 464
    .line 465
    iget v14, v14, LL/k0;->a:I

    .line 466
    .line 467
    if-lez v14, :cond_11

    .line 468
    .line 469
    const/4 v5, 0x1

    .line 470
    goto :goto_e

    .line 471
    :cond_11
    add-int/lit8 v5, v5, 0x1

    .line 472
    .line 473
    goto :goto_d

    .line 474
    :cond_12
    move/from16 v5, p2

    .line 475
    .line 476
    :goto_e
    new-instance v14, LO/d;

    .line 477
    .line 478
    invoke-direct {v14, v0, v3, v5, v12}, LO/d;-><init>(LO/r;LO/j;Z[I)V

    .line 479
    .line 480
    .line 481
    new-instance v5, LH/k;

    .line 482
    .line 483
    invoke-direct {v5, v8}, LH/k;-><init>(I)V

    .line 484
    .line 485
    .line 486
    const/4 v12, 0x1

    .line 487
    invoke-static {v12, v9, v13, v14, v5}, LO/r;->e(ILO/v;[[[ILO/o;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 488
    .line 489
    .line 490
    move-result-object v5

    .line 491
    if-eqz v5, :cond_13

    .line 492
    .line 493
    iget-object v12, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 494
    .line 495
    check-cast v12, Ljava/lang/Integer;

    .line 496
    .line 497
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 498
    .line 499
    .line 500
    move-result v12

    .line 501
    iget-object v14, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 502
    .line 503
    check-cast v14, LO/s;

    .line 504
    .line 505
    aput-object v14, v4, v12

    .line 506
    .line 507
    :cond_13
    if-nez v5, :cond_14

    .line 508
    .line 509
    move-object/from16 v5, v16

    .line 510
    .line 511
    goto :goto_f

    .line 512
    :cond_14
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 513
    .line 514
    check-cast v5, LO/s;

    .line 515
    .line 516
    iget-object v12, v5, LO/s;->a:Lo/P;

    .line 517
    .line 518
    iget-object v5, v5, LO/s;->b:[I

    .line 519
    .line 520
    aget v5, v5, p2

    .line 521
    .line 522
    iget-object v12, v12, Lo/P;->d:[Lo/n;

    .line 523
    .line 524
    aget-object v5, v12, v5

    .line 525
    .line 526
    iget-object v5, v5, Lo/n;->d:Ljava/lang/String;

    .line 527
    .line 528
    :goto_f
    new-instance v12, LL/F;

    .line 529
    .line 530
    invoke-direct {v12, v7, v3, v5}, LL/F;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    new-instance v5, LH/k;

    .line 534
    .line 535
    const/4 v14, 0x6

    .line 536
    invoke-direct {v5, v14}, LH/k;-><init>(I)V

    .line 537
    .line 538
    .line 539
    invoke-static {v6, v9, v13, v12, v5}, LO/r;->e(ILO/v;[[[ILO/o;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    if-eqz v5, :cond_15

    .line 544
    .line 545
    iget-object v12, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 546
    .line 547
    check-cast v12, Ljava/lang/Integer;

    .line 548
    .line 549
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 550
    .line 551
    .line 552
    move-result v12

    .line 553
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 554
    .line 555
    check-cast v5, LO/s;

    .line 556
    .line 557
    aput-object v5, v4, v12

    .line 558
    .line 559
    :cond_15
    move/from16 v5, p2

    .line 560
    .line 561
    :goto_10
    if-ge v5, v2, :cond_1d

    .line 562
    .line 563
    aget v12, v10, v5

    .line 564
    .line 565
    if-eq v12, v7, :cond_1c

    .line 566
    .line 567
    const/4 v14, 0x1

    .line 568
    if-eq v12, v14, :cond_1c

    .line 569
    .line 570
    if-eq v12, v6, :cond_1c

    .line 571
    .line 572
    if-eq v12, v8, :cond_1c

    .line 573
    .line 574
    aget-object v12, v11, v5

    .line 575
    .line 576
    aget-object v14, v13, v5

    .line 577
    .line 578
    move/from16 v15, p2

    .line 579
    .line 580
    move/from16 v18, v15

    .line 581
    .line 582
    move-object/from16 v6, v16

    .line 583
    .line 584
    move-object/from16 v20, v6

    .line 585
    .line 586
    :goto_11
    iget v8, v12, LL/k0;->a:I

    .line 587
    .line 588
    if-ge v15, v8, :cond_1a

    .line 589
    .line 590
    invoke-virtual {v12, v15}, LL/k0;->a(I)Lo/P;

    .line 591
    .line 592
    .line 593
    move-result-object v8

    .line 594
    aget-object v21, v14, v15

    .line 595
    .line 596
    move/from16 v23, v5

    .line 597
    .line 598
    move-object/from16 v7, v20

    .line 599
    .line 600
    move/from16 v20, v18

    .line 601
    .line 602
    move-object/from16 v18, v6

    .line 603
    .line 604
    move/from16 v6, p2

    .line 605
    .line 606
    :goto_12
    iget v5, v8, Lo/P;->a:I

    .line 607
    .line 608
    if-ge v6, v5, :cond_19

    .line 609
    .line 610
    aget v5, v21, v6

    .line 611
    .line 612
    move/from16 v24, v6

    .line 613
    .line 614
    iget-boolean v6, v3, LO/j;->w:Z

    .line 615
    .line 616
    invoke-static {v5, v6}, Lv/f;->m(IZ)Z

    .line 617
    .line 618
    .line 619
    move-result v5

    .line 620
    if-eqz v5, :cond_17

    .line 621
    .line 622
    iget-object v5, v8, Lo/P;->d:[Lo/n;

    .line 623
    .line 624
    aget-object v5, v5, v24

    .line 625
    .line 626
    new-instance v6, LO/h;

    .line 627
    .line 628
    move-object/from16 v25, v8

    .line 629
    .line 630
    aget v8, v21, v24

    .line 631
    .line 632
    invoke-direct {v6, v5, v8}, LO/h;-><init>(Lo/n;I)V

    .line 633
    .line 634
    .line 635
    if-eqz v7, :cond_16

    .line 636
    .line 637
    sget-object v5, LS0/z;->a:LS0/x;

    .line 638
    .line 639
    iget-boolean v8, v6, LO/h;->k:Z

    .line 640
    .line 641
    move-object/from16 v26, v10

    .line 642
    .line 643
    iget-boolean v10, v7, LO/h;->k:Z

    .line 644
    .line 645
    invoke-virtual {v5, v8, v10}, LS0/x;->c(ZZ)LS0/z;

    .line 646
    .line 647
    .line 648
    move-result-object v5

    .line 649
    iget-boolean v8, v6, LO/h;->j:Z

    .line 650
    .line 651
    iget-boolean v10, v7, LO/h;->j:Z

    .line 652
    .line 653
    invoke-virtual {v5, v8, v10}, LS0/z;->c(ZZ)LS0/z;

    .line 654
    .line 655
    .line 656
    move-result-object v5

    .line 657
    invoke-virtual {v5}, LS0/z;->e()I

    .line 658
    .line 659
    .line 660
    move-result v5

    .line 661
    if-lez v5, :cond_18

    .line 662
    .line 663
    goto :goto_13

    .line 664
    :cond_16
    move-object/from16 v26, v10

    .line 665
    .line 666
    :goto_13
    move-object v7, v6

    .line 667
    move/from16 v20, v24

    .line 668
    .line 669
    move-object/from16 v18, v25

    .line 670
    .line 671
    goto :goto_14

    .line 672
    :cond_17
    move-object/from16 v25, v8

    .line 673
    .line 674
    move-object/from16 v26, v10

    .line 675
    .line 676
    :cond_18
    :goto_14
    add-int/lit8 v6, v24, 0x1

    .line 677
    .line 678
    move-object/from16 v8, v25

    .line 679
    .line 680
    move-object/from16 v10, v26

    .line 681
    .line 682
    goto :goto_12

    .line 683
    :cond_19
    move-object/from16 v26, v10

    .line 684
    .line 685
    add-int/lit8 v15, v15, 0x1

    .line 686
    .line 687
    move-object/from16 v6, v18

    .line 688
    .line 689
    move/from16 v18, v20

    .line 690
    .line 691
    move/from16 v5, v23

    .line 692
    .line 693
    move-object/from16 v20, v7

    .line 694
    .line 695
    const/4 v7, 0x2

    .line 696
    goto :goto_11

    .line 697
    :cond_1a
    move/from16 v23, v5

    .line 698
    .line 699
    move-object/from16 v26, v10

    .line 700
    .line 701
    if-nez v6, :cond_1b

    .line 702
    .line 703
    move-object/from16 v5, v16

    .line 704
    .line 705
    goto :goto_15

    .line 706
    :cond_1b
    new-instance v5, LO/s;

    .line 707
    .line 708
    filled-new-array/range {v18 .. v18}, [I

    .line 709
    .line 710
    .line 711
    move-result-object v7

    .line 712
    move/from16 v8, p2

    .line 713
    .line 714
    invoke-direct {v5, v8, v6, v7}, LO/s;-><init>(ILo/P;[I)V

    .line 715
    .line 716
    .line 717
    :goto_15
    aput-object v5, v4, v23

    .line 718
    .line 719
    goto :goto_16

    .line 720
    :cond_1c
    move/from16 v23, v5

    .line 721
    .line 722
    move-object/from16 v26, v10

    .line 723
    .line 724
    :goto_16
    add-int/lit8 v5, v23, 0x1

    .line 725
    .line 726
    move-object/from16 v10, v26

    .line 727
    .line 728
    const/16 p2, 0x0

    .line 729
    .line 730
    const/4 v6, 0x3

    .line 731
    const/4 v7, 0x2

    .line 732
    const/4 v8, 0x4

    .line 733
    goto/16 :goto_10

    .line 734
    .line 735
    :cond_1d
    iget v5, v9, LO/v;->a:I

    .line 736
    .line 737
    new-instance v6, Ljava/util/HashMap;

    .line 738
    .line 739
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 740
    .line 741
    .line 742
    const/4 v7, 0x0

    .line 743
    :goto_17
    if-ge v7, v5, :cond_20

    .line 744
    .line 745
    iget-object v8, v9, LO/v;->c:[LL/k0;

    .line 746
    .line 747
    aget-object v8, v8, v7

    .line 748
    .line 749
    const/4 v10, 0x0

    .line 750
    :goto_18
    iget v11, v8, LL/k0;->a:I

    .line 751
    .line 752
    if-ge v10, v11, :cond_1f

    .line 753
    .line 754
    invoke-virtual {v8, v10}, LL/k0;->a(I)Lo/P;

    .line 755
    .line 756
    .line 757
    move-result-object v11

    .line 758
    iget-object v12, v3, Lo/T;->p:LS0/e0;

    .line 759
    .line 760
    invoke-virtual {v12, v11}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v11

    .line 764
    if-nez v11, :cond_1e

    .line 765
    .line 766
    add-int/lit8 v10, v10, 0x1

    .line 767
    .line 768
    goto :goto_18

    .line 769
    :cond_1e
    new-instance v0, Ljava/lang/ClassCastException;

    .line 770
    .line 771
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 772
    .line 773
    .line 774
    throw v0

    .line 775
    :cond_1f
    add-int/lit8 v7, v7, 0x1

    .line 776
    .line 777
    goto :goto_17

    .line 778
    :cond_20
    iget-object v7, v9, LO/v;->f:LL/k0;

    .line 779
    .line 780
    const/4 v8, 0x0

    .line 781
    :goto_19
    iget v10, v7, LL/k0;->a:I

    .line 782
    .line 783
    if-ge v8, v10, :cond_22

    .line 784
    .line 785
    invoke-virtual {v7, v8}, LL/k0;->a(I)Lo/P;

    .line 786
    .line 787
    .line 788
    move-result-object v10

    .line 789
    iget-object v11, v3, Lo/T;->p:LS0/e0;

    .line 790
    .line 791
    invoke-virtual {v11, v10}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object v10

    .line 795
    if-nez v10, :cond_21

    .line 796
    .line 797
    add-int/lit8 v8, v8, 0x1

    .line 798
    .line 799
    goto :goto_19

    .line 800
    :cond_21
    new-instance v0, Ljava/lang/ClassCastException;

    .line 801
    .line 802
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 803
    .line 804
    .line 805
    throw v0

    .line 806
    :cond_22
    const/4 v7, 0x0

    .line 807
    :goto_1a
    if-ge v7, v5, :cond_24

    .line 808
    .line 809
    iget-object v8, v9, LO/v;->b:[I

    .line 810
    .line 811
    aget v8, v8, v7

    .line 812
    .line 813
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 814
    .line 815
    .line 816
    move-result-object v8

    .line 817
    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v8

    .line 821
    if-nez v8, :cond_23

    .line 822
    .line 823
    add-int/lit8 v7, v7, 0x1

    .line 824
    .line 825
    goto :goto_1a

    .line 826
    :cond_23
    new-instance v0, Ljava/lang/ClassCastException;

    .line 827
    .line 828
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 829
    .line 830
    .line 831
    throw v0

    .line 832
    :cond_24
    iget v5, v9, LO/v;->a:I

    .line 833
    .line 834
    const/4 v6, 0x0

    .line 835
    :goto_1b
    if-ge v6, v5, :cond_28

    .line 836
    .line 837
    iget-object v7, v9, LO/v;->c:[LL/k0;

    .line 838
    .line 839
    aget-object v7, v7, v6

    .line 840
    .line 841
    iget-object v8, v3, LO/j;->y:Landroid/util/SparseArray;

    .line 842
    .line 843
    invoke-virtual {v8, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 844
    .line 845
    .line 846
    move-result-object v8

    .line 847
    check-cast v8, Ljava/util/Map;

    .line 848
    .line 849
    if-eqz v8, :cond_27

    .line 850
    .line 851
    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 852
    .line 853
    .line 854
    move-result v8

    .line 855
    if-eqz v8, :cond_27

    .line 856
    .line 857
    iget-object v8, v3, LO/j;->y:Landroid/util/SparseArray;

    .line 858
    .line 859
    invoke-virtual {v8, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v8

    .line 863
    check-cast v8, Ljava/util/Map;

    .line 864
    .line 865
    if-eqz v8, :cond_26

    .line 866
    .line 867
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    move-result-object v7

    .line 871
    if-nez v7, :cond_25

    .line 872
    .line 873
    goto :goto_1c

    .line 874
    :cond_25
    new-instance v0, Ljava/lang/ClassCastException;

    .line 875
    .line 876
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 877
    .line 878
    .line 879
    throw v0

    .line 880
    :cond_26
    :goto_1c
    aput-object v16, v4, v6

    .line 881
    .line 882
    :cond_27
    add-int/lit8 v6, v6, 0x1

    .line 883
    .line 884
    goto :goto_1b

    .line 885
    :cond_28
    const/4 v5, 0x0

    .line 886
    :goto_1d
    if-ge v5, v2, :cond_2b

    .line 887
    .line 888
    iget-object v6, v9, LO/v;->b:[I

    .line 889
    .line 890
    aget v6, v6, v5

    .line 891
    .line 892
    iget-object v7, v3, LO/j;->z:Landroid/util/SparseBooleanArray;

    .line 893
    .line 894
    invoke-virtual {v7, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 895
    .line 896
    .line 897
    move-result v7

    .line 898
    if-nez v7, :cond_29

    .line 899
    .line 900
    iget-object v7, v3, Lo/T;->q:LS0/M;

    .line 901
    .line 902
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 903
    .line 904
    .line 905
    move-result-object v6

    .line 906
    invoke-virtual {v7, v6}, LS0/D;->contains(Ljava/lang/Object;)Z

    .line 907
    .line 908
    .line 909
    move-result v6

    .line 910
    if-eqz v6, :cond_2a

    .line 911
    .line 912
    :cond_29
    aput-object v16, v4, v5

    .line 913
    .line 914
    :cond_2a
    add-int/lit8 v5, v5, 0x1

    .line 915
    .line 916
    goto :goto_1d

    .line 917
    :cond_2b
    iget-object v5, v0, LO/r;->d:LB/k;

    .line 918
    .line 919
    iget-object v0, v0, LO/w;->b:LP/d;

    .line 920
    .line 921
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 922
    .line 923
    .line 924
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 925
    .line 926
    .line 927
    new-instance v5, Ljava/util/ArrayList;

    .line 928
    .line 929
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 930
    .line 931
    .line 932
    const/4 v6, 0x0

    .line 933
    :goto_1e
    array-length v7, v4

    .line 934
    const-wide/16 v10, 0x0

    .line 935
    .line 936
    if-ge v6, v7, :cond_2d

    .line 937
    .line 938
    aget-object v7, v4, v6

    .line 939
    .line 940
    if-eqz v7, :cond_2c

    .line 941
    .line 942
    iget-object v7, v7, LO/s;->b:[I

    .line 943
    .line 944
    array-length v7, v7

    .line 945
    const/4 v12, 0x1

    .line 946
    if-le v7, v12, :cond_2c

    .line 947
    .line 948
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 949
    .line 950
    .line 951
    move-result-object v7

    .line 952
    new-instance v8, LO/a;

    .line 953
    .line 954
    invoke-direct {v8, v10, v11, v10, v11}, LO/a;-><init>(JJ)V

    .line 955
    .line 956
    .line 957
    invoke-virtual {v7, v8}, LS0/C;->a(Ljava/lang/Object;)V

    .line 958
    .line 959
    .line 960
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 961
    .line 962
    .line 963
    move-object/from16 v7, v16

    .line 964
    .line 965
    goto :goto_1f

    .line 966
    :cond_2c
    move-object/from16 v7, v16

    .line 967
    .line 968
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 969
    .line 970
    .line 971
    :goto_1f
    add-int/lit8 v6, v6, 0x1

    .line 972
    .line 973
    move-object/from16 v16, v7

    .line 974
    .line 975
    goto :goto_1e

    .line 976
    :cond_2d
    move-object/from16 v7, v16

    .line 977
    .line 978
    array-length v6, v4

    .line 979
    new-array v8, v6, [[J

    .line 980
    .line 981
    const/4 v12, 0x0

    .line 982
    :goto_20
    array-length v13, v4

    .line 983
    if-ge v12, v13, :cond_31

    .line 984
    .line 985
    aget-object v13, v4, v12

    .line 986
    .line 987
    if-nez v13, :cond_2e

    .line 988
    .line 989
    const/4 v7, 0x0

    .line 990
    new-array v13, v7, [J

    .line 991
    .line 992
    aput-object v13, v8, v12

    .line 993
    .line 994
    goto :goto_22

    .line 995
    :cond_2e
    iget-object v7, v13, LO/s;->b:[I

    .line 996
    .line 997
    array-length v10, v7

    .line 998
    new-array v10, v10, [J

    .line 999
    .line 1000
    aput-object v10, v8, v12

    .line 1001
    .line 1002
    const/4 v10, 0x0

    .line 1003
    :goto_21
    array-length v11, v7

    .line 1004
    if-ge v10, v11, :cond_30

    .line 1005
    .line 1006
    iget-object v11, v13, LO/s;->a:Lo/P;

    .line 1007
    .line 1008
    aget v20, v7, v10

    .line 1009
    .line 1010
    iget-object v11, v11, Lo/P;->d:[Lo/n;

    .line 1011
    .line 1012
    aget-object v11, v11, v20

    .line 1013
    .line 1014
    iget v11, v11, Lo/n;->j:I

    .line 1015
    .line 1016
    const-wide/16 v23, -0x1

    .line 1017
    .line 1018
    int-to-long v14, v11

    .line 1019
    aget-object v11, v8, v12

    .line 1020
    .line 1021
    cmp-long v20, v14, v23

    .line 1022
    .line 1023
    if-nez v20, :cond_2f

    .line 1024
    .line 1025
    const-wide/16 v14, 0x0

    .line 1026
    .line 1027
    :cond_2f
    aput-wide v14, v11, v10

    .line 1028
    .line 1029
    add-int/lit8 v10, v10, 0x1

    .line 1030
    .line 1031
    goto :goto_21

    .line 1032
    :cond_30
    aget-object v7, v8, v12

    .line 1033
    .line 1034
    invoke-static {v7}, Ljava/util/Arrays;->sort([J)V

    .line 1035
    .line 1036
    .line 1037
    :goto_22
    add-int/lit8 v12, v12, 0x1

    .line 1038
    .line 1039
    const/4 v7, 0x0

    .line 1040
    const-wide/16 v10, 0x0

    .line 1041
    .line 1042
    goto :goto_20

    .line 1043
    :cond_31
    const-wide/16 v23, -0x1

    .line 1044
    .line 1045
    new-array v7, v6, [I

    .line 1046
    .line 1047
    new-array v10, v6, [J

    .line 1048
    .line 1049
    const/4 v11, 0x0

    .line 1050
    :goto_23
    if-ge v11, v6, :cond_33

    .line 1051
    .line 1052
    aget-object v12, v8, v11

    .line 1053
    .line 1054
    array-length v13, v12

    .line 1055
    if-nez v13, :cond_32

    .line 1056
    .line 1057
    const-wide/16 v14, 0x0

    .line 1058
    .line 1059
    goto :goto_24

    .line 1060
    :cond_32
    const/4 v13, 0x0

    .line 1061
    aget-wide v14, v12, v13

    .line 1062
    .line 1063
    :goto_24
    aput-wide v14, v10, v11

    .line 1064
    .line 1065
    add-int/lit8 v11, v11, 0x1

    .line 1066
    .line 1067
    goto :goto_23

    .line 1068
    :cond_33
    invoke-static {v5, v10}, LO/b;->v(Ljava/util/ArrayList;[J)V

    .line 1069
    .line 1070
    .line 1071
    const-string v11, "expectedValuesPerKey"

    .line 1072
    .line 1073
    const/4 v12, 0x2

    .line 1074
    invoke-static {v11, v12}, LS0/r;->d(Ljava/lang/String;I)V

    .line 1075
    .line 1076
    .line 1077
    new-instance v11, Ljava/util/TreeMap;

    .line 1078
    .line 1079
    sget-object v12, LS0/X;->k:LS0/X;

    .line 1080
    .line 1081
    invoke-direct {v11, v12}, Ljava/util/TreeMap;-><init>(Ljava/util/Comparator;)V

    .line 1082
    .line 1083
    .line 1084
    new-instance v12, LS0/V;

    .line 1085
    .line 1086
    invoke-direct {v12}, LS0/V;-><init>()V

    .line 1087
    .line 1088
    .line 1089
    new-instance v13, LS0/W;

    .line 1090
    .line 1091
    invoke-direct {v13, v11}, LS0/W;-><init>(Ljava/util/Map;)V

    .line 1092
    .line 1093
    .line 1094
    iput-object v12, v13, LS0/W;->o:LS0/V;

    .line 1095
    .line 1096
    const/4 v11, 0x0

    .line 1097
    :goto_25
    if-ge v11, v6, :cond_3c

    .line 1098
    .line 1099
    aget-object v12, v8, v11

    .line 1100
    .line 1101
    array-length v14, v12

    .line 1102
    const/4 v15, 0x1

    .line 1103
    if-gt v14, v15, :cond_34

    .line 1104
    .line 1105
    move-object/from16 v26, v0

    .line 1106
    .line 1107
    move/from16 v18, v6

    .line 1108
    .line 1109
    move-object/from16 v21, v7

    .line 1110
    .line 1111
    goto/16 :goto_2b

    .line 1112
    .line 1113
    :cond_34
    array-length v12, v12

    .line 1114
    new-array v14, v12, [D

    .line 1115
    .line 1116
    move-object/from16 v26, v0

    .line 1117
    .line 1118
    const/4 v15, 0x0

    .line 1119
    :goto_26
    aget-object v0, v8, v11

    .line 1120
    .line 1121
    move/from16 v18, v6

    .line 1122
    .line 1123
    array-length v6, v0

    .line 1124
    const-wide/16 v19, 0x0

    .line 1125
    .line 1126
    if-ge v15, v6, :cond_36

    .line 1127
    .line 1128
    move-object/from16 v21, v7

    .line 1129
    .line 1130
    aget-wide v6, v0, v15

    .line 1131
    .line 1132
    cmp-long v0, v6, v23

    .line 1133
    .line 1134
    if-nez v0, :cond_35

    .line 1135
    .line 1136
    goto :goto_27

    .line 1137
    :cond_35
    long-to-double v6, v6

    .line 1138
    invoke-static {v6, v7}, Ljava/lang/Math;->log(D)D

    .line 1139
    .line 1140
    .line 1141
    move-result-wide v19

    .line 1142
    :goto_27
    aput-wide v19, v14, v15

    .line 1143
    .line 1144
    add-int/lit8 v15, v15, 0x1

    .line 1145
    .line 1146
    move/from16 v6, v18

    .line 1147
    .line 1148
    move-object/from16 v7, v21

    .line 1149
    .line 1150
    goto :goto_26

    .line 1151
    :cond_36
    move-object/from16 v21, v7

    .line 1152
    .line 1153
    add-int/lit8 v12, v12, -0x1

    .line 1154
    .line 1155
    aget-wide v6, v14, v12

    .line 1156
    .line 1157
    const/4 v0, 0x0

    .line 1158
    aget-wide v27, v14, v0

    .line 1159
    .line 1160
    sub-double v6, v6, v27

    .line 1161
    .line 1162
    const/4 v0, 0x0

    .line 1163
    :goto_28
    if-ge v0, v12, :cond_3b

    .line 1164
    .line 1165
    aget-wide v27, v14, v0

    .line 1166
    .line 1167
    add-int/lit8 v0, v0, 0x1

    .line 1168
    .line 1169
    aget-wide v29, v14, v0

    .line 1170
    .line 1171
    add-double v27, v27, v29

    .line 1172
    .line 1173
    const-wide/high16 v29, 0x3fe0000000000000L    # 0.5

    .line 1174
    .line 1175
    mul-double v27, v27, v29

    .line 1176
    .line 1177
    cmpl-double v15, v6, v19

    .line 1178
    .line 1179
    if-nez v15, :cond_37

    .line 1180
    .line 1181
    const-wide/high16 v27, 0x3ff0000000000000L    # 1.0

    .line 1182
    .line 1183
    goto :goto_29

    .line 1184
    :cond_37
    const/4 v15, 0x0

    .line 1185
    aget-wide v29, v14, v15

    .line 1186
    .line 1187
    sub-double v27, v27, v29

    .line 1188
    .line 1189
    div-double v27, v27, v6

    .line 1190
    .line 1191
    :goto_29
    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v15

    .line 1195
    move/from16 v22, v0

    .line 1196
    .line 1197
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v0

    .line 1201
    move-wide/from16 v27, v6

    .line 1202
    .line 1203
    iget-object v6, v13, LS0/W;->m:Ljava/util/Map;

    .line 1204
    .line 1205
    invoke-interface {v6, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v7

    .line 1209
    check-cast v7, Ljava/util/Collection;

    .line 1210
    .line 1211
    if-nez v7, :cond_39

    .line 1212
    .line 1213
    invoke-virtual {v13}, LS0/W;->d()Ljava/util/Collection;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v7

    .line 1217
    invoke-interface {v7, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1218
    .line 1219
    .line 1220
    move-result v0

    .line 1221
    if-eqz v0, :cond_38

    .line 1222
    .line 1223
    iget v0, v13, LS0/W;->n:I

    .line 1224
    .line 1225
    const/16 v17, 0x1

    .line 1226
    .line 1227
    add-int/lit8 v0, v0, 0x1

    .line 1228
    .line 1229
    iput v0, v13, LS0/W;->n:I

    .line 1230
    .line 1231
    invoke-interface {v6, v15, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    goto :goto_2a

    .line 1235
    :cond_38
    new-instance v0, Ljava/lang/AssertionError;

    .line 1236
    .line 1237
    const-string v2, "New Collection violated the Collection spec"

    .line 1238
    .line 1239
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 1240
    .line 1241
    .line 1242
    throw v0

    .line 1243
    :cond_39
    const/16 v17, 0x1

    .line 1244
    .line 1245
    invoke-interface {v7, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v0

    .line 1249
    if-eqz v0, :cond_3a

    .line 1250
    .line 1251
    iget v0, v13, LS0/W;->n:I

    .line 1252
    .line 1253
    add-int/lit8 v0, v0, 0x1

    .line 1254
    .line 1255
    iput v0, v13, LS0/W;->n:I

    .line 1256
    .line 1257
    :cond_3a
    :goto_2a
    move/from16 v0, v22

    .line 1258
    .line 1259
    move-wide/from16 v6, v27

    .line 1260
    .line 1261
    goto :goto_28

    .line 1262
    :cond_3b
    :goto_2b
    add-int/lit8 v11, v11, 0x1

    .line 1263
    .line 1264
    move/from16 v6, v18

    .line 1265
    .line 1266
    move-object/from16 v7, v21

    .line 1267
    .line 1268
    move-object/from16 v0, v26

    .line 1269
    .line 1270
    goto/16 :goto_25

    .line 1271
    .line 1272
    :cond_3c
    move-object/from16 v26, v0

    .line 1273
    .line 1274
    move-object/from16 v21, v7

    .line 1275
    .line 1276
    iget-object v0, v13, LS0/o;->k:Ljava/util/Collection;

    .line 1277
    .line 1278
    if-nez v0, :cond_3d

    .line 1279
    .line 1280
    new-instance v0, LS0/n;

    .line 1281
    .line 1282
    const/4 v15, 0x0

    .line 1283
    invoke-direct {v0, v15, v13}, LS0/n;-><init>(ILjava/io/Serializable;)V

    .line 1284
    .line 1285
    .line 1286
    iput-object v0, v13, LS0/o;->k:Ljava/util/Collection;

    .line 1287
    .line 1288
    :cond_3d
    invoke-static {v0}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v0

    .line 1292
    const/4 v6, 0x0

    .line 1293
    :goto_2c
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 1294
    .line 1295
    .line 1296
    move-result v7

    .line 1297
    if-ge v6, v7, :cond_3e

    .line 1298
    .line 1299
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v7

    .line 1303
    check-cast v7, Ljava/lang/Integer;

    .line 1304
    .line 1305
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1306
    .line 1307
    .line 1308
    move-result v7

    .line 1309
    aget v11, v21, v7

    .line 1310
    .line 1311
    const/16 v17, 0x1

    .line 1312
    .line 1313
    add-int/lit8 v11, v11, 0x1

    .line 1314
    .line 1315
    aput v11, v21, v7

    .line 1316
    .line 1317
    aget-object v12, v8, v7

    .line 1318
    .line 1319
    aget-wide v11, v12, v11

    .line 1320
    .line 1321
    aput-wide v11, v10, v7

    .line 1322
    .line 1323
    invoke-static {v5, v10}, LO/b;->v(Ljava/util/ArrayList;[J)V

    .line 1324
    .line 1325
    .line 1326
    add-int/lit8 v6, v6, 0x1

    .line 1327
    .line 1328
    goto :goto_2c

    .line 1329
    :cond_3e
    const/4 v0, 0x0

    .line 1330
    :goto_2d
    array-length v6, v4

    .line 1331
    if-ge v0, v6, :cond_40

    .line 1332
    .line 1333
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v6

    .line 1337
    if-eqz v6, :cond_3f

    .line 1338
    .line 1339
    aget-wide v6, v10, v0

    .line 1340
    .line 1341
    const-wide/16 v11, 0x2

    .line 1342
    .line 1343
    mul-long/2addr v6, v11

    .line 1344
    aput-wide v6, v10, v0

    .line 1345
    .line 1346
    :cond_3f
    add-int/lit8 v0, v0, 0x1

    .line 1347
    .line 1348
    goto :goto_2d

    .line 1349
    :cond_40
    invoke-static {v5, v10}, LO/b;->v(Ljava/util/ArrayList;[J)V

    .line 1350
    .line 1351
    .line 1352
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v0

    .line 1356
    const/4 v6, 0x0

    .line 1357
    :goto_2e
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1358
    .line 1359
    .line 1360
    move-result v7

    .line 1361
    if-ge v6, v7, :cond_42

    .line 1362
    .line 1363
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v7

    .line 1367
    check-cast v7, LS0/F;

    .line 1368
    .line 1369
    if-nez v7, :cond_41

    .line 1370
    .line 1371
    sget-object v7, LS0/Z;->n:LS0/Z;

    .line 1372
    .line 1373
    goto :goto_2f

    .line 1374
    :cond_41
    invoke-virtual {v7}, LS0/F;->f()LS0/Z;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v7

    .line 1378
    :goto_2f
    invoke-virtual {v0, v7}, LS0/C;->a(Ljava/lang/Object;)V

    .line 1379
    .line 1380
    .line 1381
    add-int/lit8 v6, v6, 0x1

    .line 1382
    .line 1383
    goto :goto_2e

    .line 1384
    :cond_42
    invoke-virtual {v0}, LS0/F;->f()LS0/Z;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v0

    .line 1388
    array-length v5, v4

    .line 1389
    new-array v5, v5, [LO/t;

    .line 1390
    .line 1391
    const/4 v8, 0x0

    .line 1392
    :goto_30
    array-length v6, v4

    .line 1393
    if-ge v8, v6, :cond_46

    .line 1394
    .line 1395
    aget-object v6, v4, v8

    .line 1396
    .line 1397
    if-eqz v6, :cond_45

    .line 1398
    .line 1399
    iget-object v7, v6, LO/s;->b:[I

    .line 1400
    .line 1401
    array-length v10, v7

    .line 1402
    if-nez v10, :cond_43

    .line 1403
    .line 1404
    goto :goto_32

    .line 1405
    :cond_43
    array-length v10, v7

    .line 1406
    const/4 v12, 0x1

    .line 1407
    if-ne v10, v12, :cond_44

    .line 1408
    .line 1409
    new-instance v10, LO/u;

    .line 1410
    .line 1411
    iget-object v6, v6, LO/s;->a:Lo/P;

    .line 1412
    .line 1413
    const/4 v15, 0x0

    .line 1414
    aget v7, v7, v15

    .line 1415
    .line 1416
    filled-new-array {v7}, [I

    .line 1417
    .line 1418
    .line 1419
    move-result-object v7

    .line 1420
    invoke-direct {v10, v6, v7}, LO/c;-><init>(Lo/P;[I)V

    .line 1421
    .line 1422
    .line 1423
    goto :goto_31

    .line 1424
    :cond_44
    iget-object v6, v6, LO/s;->a:Lo/P;

    .line 1425
    .line 1426
    invoke-virtual {v0, v8}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v10

    .line 1430
    move-object/from16 v33, v10

    .line 1431
    .line 1432
    check-cast v33, LS0/I;

    .line 1433
    .line 1434
    new-instance v23, LO/b;

    .line 1435
    .line 1436
    const/16 v10, 0x2710

    .line 1437
    .line 1438
    int-to-long v10, v10

    .line 1439
    const/16 v12, 0x61a8

    .line 1440
    .line 1441
    int-to-long v12, v12

    .line 1442
    move-wide/from16 v31, v12

    .line 1443
    .line 1444
    move-object/from16 v24, v6

    .line 1445
    .line 1446
    move-object/from16 v25, v7

    .line 1447
    .line 1448
    move-wide/from16 v27, v10

    .line 1449
    .line 1450
    move-wide/from16 v29, v12

    .line 1451
    .line 1452
    invoke-direct/range {v23 .. v33}, LO/b;-><init>(Lo/P;[ILP/d;JJJLS0/I;)V

    .line 1453
    .line 1454
    .line 1455
    move-object/from16 v10, v23

    .line 1456
    .line 1457
    :goto_31
    aput-object v10, v5, v8

    .line 1458
    .line 1459
    :cond_45
    :goto_32
    add-int/lit8 v8, v8, 0x1

    .line 1460
    .line 1461
    goto :goto_30

    .line 1462
    :cond_46
    new-array v0, v2, [Lv/g0;

    .line 1463
    .line 1464
    const/4 v8, 0x0

    .line 1465
    :goto_33
    const/4 v4, -0x2

    .line 1466
    if-ge v8, v2, :cond_4a

    .line 1467
    .line 1468
    iget-object v6, v9, LO/v;->b:[I

    .line 1469
    .line 1470
    aget v6, v6, v8

    .line 1471
    .line 1472
    iget-object v7, v3, LO/j;->z:Landroid/util/SparseBooleanArray;

    .line 1473
    .line 1474
    invoke-virtual {v7, v8}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1475
    .line 1476
    .line 1477
    move-result v7

    .line 1478
    if-nez v7, :cond_49

    .line 1479
    .line 1480
    iget-object v7, v3, Lo/T;->q:LS0/M;

    .line 1481
    .line 1482
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v6

    .line 1486
    invoke-virtual {v7, v6}, LS0/D;->contains(Ljava/lang/Object;)Z

    .line 1487
    .line 1488
    .line 1489
    move-result v6

    .line 1490
    if-eqz v6, :cond_47

    .line 1491
    .line 1492
    goto :goto_34

    .line 1493
    :cond_47
    iget-object v6, v9, LO/v;->b:[I

    .line 1494
    .line 1495
    aget v6, v6, v8

    .line 1496
    .line 1497
    if-eq v6, v4, :cond_48

    .line 1498
    .line 1499
    aget-object v4, v5, v8

    .line 1500
    .line 1501
    if-eqz v4, :cond_49

    .line 1502
    .line 1503
    :cond_48
    sget-object v4, Lv/g0;->c:Lv/g0;

    .line 1504
    .line 1505
    goto :goto_35

    .line 1506
    :cond_49
    :goto_34
    const/4 v4, 0x0

    .line 1507
    :goto_35
    aput-object v4, v0, v8

    .line 1508
    .line 1509
    add-int/lit8 v8, v8, 0x1

    .line 1510
    .line 1511
    goto :goto_33

    .line 1512
    :cond_4a
    iget-object v2, v3, Lo/T;->m:Lo/Q;

    .line 1513
    .line 1514
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1515
    .line 1516
    .line 1517
    invoke-static {v0, v5}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 1518
    .line 1519
    .line 1520
    move-result-object v0

    .line 1521
    iget-object v2, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1522
    .line 1523
    check-cast v2, [LO/t;

    .line 1524
    .line 1525
    array-length v3, v2

    .line 1526
    new-array v3, v3, [Ljava/util/List;

    .line 1527
    .line 1528
    const/4 v8, 0x0

    .line 1529
    :goto_36
    array-length v5, v2

    .line 1530
    if-ge v8, v5, :cond_4c

    .line 1531
    .line 1532
    aget-object v5, v2, v8

    .line 1533
    .line 1534
    if-eqz v5, :cond_4b

    .line 1535
    .line 1536
    invoke-static {v5}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v5

    .line 1540
    goto :goto_37

    .line 1541
    :cond_4b
    sget-object v5, LS0/I;->k:LS0/G;

    .line 1542
    .line 1543
    sget-object v5, LS0/Z;->n:LS0/Z;

    .line 1544
    .line 1545
    :goto_37
    aput-object v5, v3, v8

    .line 1546
    .line 1547
    add-int/lit8 v8, v8, 0x1

    .line 1548
    .line 1549
    goto :goto_36

    .line 1550
    :cond_4c
    new-instance v2, LS0/F;

    .line 1551
    .line 1552
    const/4 v5, 0x4

    .line 1553
    invoke-direct {v2, v5}, LS0/C;-><init>(I)V

    .line 1554
    .line 1555
    .line 1556
    const/4 v8, 0x0

    .line 1557
    :goto_38
    iget v5, v9, LO/v;->a:I

    .line 1558
    .line 1559
    iget-object v6, v9, LO/v;->c:[LL/k0;

    .line 1560
    .line 1561
    if-ge v8, v5, :cond_57

    .line 1562
    .line 1563
    aget-object v5, v6, v8

    .line 1564
    .line 1565
    aget-object v7, v3, v8

    .line 1566
    .line 1567
    const/4 v10, 0x0

    .line 1568
    :goto_39
    iget v11, v5, LL/k0;->a:I

    .line 1569
    .line 1570
    if-ge v10, v11, :cond_56

    .line 1571
    .line 1572
    invoke-virtual {v5, v10}, LL/k0;->a(I)Lo/P;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v11

    .line 1576
    aget-object v12, v6, v8

    .line 1577
    .line 1578
    invoke-virtual {v12, v10}, LL/k0;->a(I)Lo/P;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v12

    .line 1582
    iget v12, v12, Lo/P;->a:I

    .line 1583
    .line 1584
    new-array v13, v12, [I

    .line 1585
    .line 1586
    const/4 v14, 0x0

    .line 1587
    const/4 v15, 0x0

    .line 1588
    :goto_3a
    if-ge v14, v12, :cond_4e

    .line 1589
    .line 1590
    iget-object v4, v9, LO/v;->e:[[[I

    .line 1591
    .line 1592
    aget-object v4, v4, v8

    .line 1593
    .line 1594
    aget-object v4, v4, v10

    .line 1595
    .line 1596
    aget v4, v4, v14

    .line 1597
    .line 1598
    and-int/lit8 v4, v4, 0x7

    .line 1599
    .line 1600
    move-object/from16 v19, v3

    .line 1601
    .line 1602
    const/4 v3, 0x4

    .line 1603
    if-eq v4, v3, :cond_4d

    .line 1604
    .line 1605
    goto :goto_3b

    .line 1606
    :cond_4d
    add-int/lit8 v4, v15, 0x1

    .line 1607
    .line 1608
    aput v14, v13, v15

    .line 1609
    .line 1610
    move v15, v4

    .line 1611
    :goto_3b
    add-int/lit8 v14, v14, 0x1

    .line 1612
    .line 1613
    move-object/from16 v3, v19

    .line 1614
    .line 1615
    const/4 v4, -0x2

    .line 1616
    goto :goto_3a

    .line 1617
    :cond_4e
    move-object/from16 v19, v3

    .line 1618
    .line 1619
    const/4 v3, 0x4

    .line 1620
    invoke-static {v13, v15}, Ljava/util/Arrays;->copyOf([II)[I

    .line 1621
    .line 1622
    .line 1623
    move-result-object v4

    .line 1624
    const/16 v12, 0x10

    .line 1625
    .line 1626
    move-object/from16 v20, v5

    .line 1627
    .line 1628
    move v15, v12

    .line 1629
    const/4 v3, 0x0

    .line 1630
    const/4 v12, 0x0

    .line 1631
    const/4 v13, 0x0

    .line 1632
    const/4 v14, 0x0

    .line 1633
    :goto_3c
    array-length v5, v4

    .line 1634
    if-ge v12, v5, :cond_50

    .line 1635
    .line 1636
    aget v5, v4, v12

    .line 1637
    .line 1638
    move-object/from16 v21, v4

    .line 1639
    .line 1640
    aget-object v4, v6, v8

    .line 1641
    .line 1642
    invoke-virtual {v4, v10}, LL/k0;->a(I)Lo/P;

    .line 1643
    .line 1644
    .line 1645
    move-result-object v4

    .line 1646
    iget-object v4, v4, Lo/P;->d:[Lo/n;

    .line 1647
    .line 1648
    aget-object v4, v4, v5

    .line 1649
    .line 1650
    iget-object v4, v4, Lo/n;->n:Ljava/lang/String;

    .line 1651
    .line 1652
    add-int/lit8 v5, v14, 0x1

    .line 1653
    .line 1654
    if-nez v14, :cond_4f

    .line 1655
    .line 1656
    move-object v3, v4

    .line 1657
    const/16 v17, 0x1

    .line 1658
    .line 1659
    goto :goto_3d

    .line 1660
    :cond_4f
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1661
    .line 1662
    .line 1663
    move-result v4

    .line 1664
    const/16 v17, 0x1

    .line 1665
    .line 1666
    xor-int/lit8 v4, v4, 0x1

    .line 1667
    .line 1668
    or-int/2addr v4, v13

    .line 1669
    move v13, v4

    .line 1670
    :goto_3d
    iget-object v4, v9, LO/v;->e:[[[I

    .line 1671
    .line 1672
    aget-object v4, v4, v8

    .line 1673
    .line 1674
    aget-object v4, v4, v10

    .line 1675
    .line 1676
    aget v4, v4, v12

    .line 1677
    .line 1678
    and-int/lit8 v4, v4, 0x18

    .line 1679
    .line 1680
    invoke-static {v15, v4}, Ljava/lang/Math;->min(II)I

    .line 1681
    .line 1682
    .line 1683
    move-result v15

    .line 1684
    add-int/lit8 v12, v12, 0x1

    .line 1685
    .line 1686
    move v14, v5

    .line 1687
    move-object/from16 v4, v21

    .line 1688
    .line 1689
    goto :goto_3c

    .line 1690
    :cond_50
    const/16 v17, 0x1

    .line 1691
    .line 1692
    if-eqz v13, :cond_51

    .line 1693
    .line 1694
    iget-object v3, v9, LO/v;->d:[I

    .line 1695
    .line 1696
    aget v3, v3, v8

    .line 1697
    .line 1698
    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    .line 1699
    .line 1700
    .line 1701
    move-result v15

    .line 1702
    :cond_51
    if-eqz v15, :cond_52

    .line 1703
    .line 1704
    move/from16 v3, v17

    .line 1705
    .line 1706
    goto :goto_3e

    .line 1707
    :cond_52
    const/4 v3, 0x0

    .line 1708
    :goto_3e
    iget v4, v11, Lo/P;->a:I

    .line 1709
    .line 1710
    new-array v5, v4, [I

    .line 1711
    .line 1712
    new-array v4, v4, [Z

    .line 1713
    .line 1714
    const/4 v12, 0x0

    .line 1715
    :goto_3f
    iget v13, v11, Lo/P;->a:I

    .line 1716
    .line 1717
    if-ge v12, v13, :cond_55

    .line 1718
    .line 1719
    iget-object v13, v9, LO/v;->e:[[[I

    .line 1720
    .line 1721
    aget-object v13, v13, v8

    .line 1722
    .line 1723
    aget-object v13, v13, v10

    .line 1724
    .line 1725
    aget v13, v13, v12

    .line 1726
    .line 1727
    and-int/lit8 v13, v13, 0x7

    .line 1728
    .line 1729
    aput v13, v5, v12

    .line 1730
    .line 1731
    const/4 v13, 0x0

    .line 1732
    :goto_40
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 1733
    .line 1734
    .line 1735
    move-result v14

    .line 1736
    if-ge v13, v14, :cond_54

    .line 1737
    .line 1738
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1739
    .line 1740
    .line 1741
    move-result-object v14

    .line 1742
    check-cast v14, LO/t;

    .line 1743
    .line 1744
    invoke-interface {v14}, LO/t;->l()Lo/P;

    .line 1745
    .line 1746
    .line 1747
    move-result-object v15

    .line 1748
    invoke-virtual {v15, v11}, Lo/P;->equals(Ljava/lang/Object;)Z

    .line 1749
    .line 1750
    .line 1751
    move-result v15

    .line 1752
    if-eqz v15, :cond_53

    .line 1753
    .line 1754
    invoke-interface {v14, v12}, LO/t;->u(I)I

    .line 1755
    .line 1756
    .line 1757
    move-result v14

    .line 1758
    const/4 v15, -0x1

    .line 1759
    if-eq v14, v15, :cond_53

    .line 1760
    .line 1761
    move/from16 v13, v17

    .line 1762
    .line 1763
    goto :goto_41

    .line 1764
    :cond_53
    add-int/lit8 v13, v13, 0x1

    .line 1765
    .line 1766
    goto :goto_40

    .line 1767
    :cond_54
    const/4 v13, 0x0

    .line 1768
    :goto_41
    aput-boolean v13, v4, v12

    .line 1769
    .line 1770
    add-int/lit8 v12, v12, 0x1

    .line 1771
    .line 1772
    goto :goto_3f

    .line 1773
    :cond_55
    new-instance v12, Lo/U;

    .line 1774
    .line 1775
    invoke-direct {v12, v11, v3, v5, v4}, Lo/U;-><init>(Lo/P;Z[I[Z)V

    .line 1776
    .line 1777
    .line 1778
    invoke-virtual {v2, v12}, LS0/C;->a(Ljava/lang/Object;)V

    .line 1779
    .line 1780
    .line 1781
    add-int/lit8 v10, v10, 0x1

    .line 1782
    .line 1783
    move-object/from16 v3, v19

    .line 1784
    .line 1785
    move-object/from16 v5, v20

    .line 1786
    .line 1787
    const/4 v4, -0x2

    .line 1788
    goto/16 :goto_39

    .line 1789
    .line 1790
    :cond_56
    move-object/from16 v19, v3

    .line 1791
    .line 1792
    const/16 v17, 0x1

    .line 1793
    .line 1794
    add-int/lit8 v8, v8, 0x1

    .line 1795
    .line 1796
    const/4 v4, -0x2

    .line 1797
    goto/16 :goto_38

    .line 1798
    .line 1799
    :cond_57
    const/16 v17, 0x1

    .line 1800
    .line 1801
    iget-object v3, v9, LO/v;->f:LL/k0;

    .line 1802
    .line 1803
    const/4 v8, 0x0

    .line 1804
    :goto_42
    iget v4, v3, LL/k0;->a:I

    .line 1805
    .line 1806
    if-ge v8, v4, :cond_58

    .line 1807
    .line 1808
    invoke-virtual {v3, v8}, LL/k0;->a(I)Lo/P;

    .line 1809
    .line 1810
    .line 1811
    move-result-object v4

    .line 1812
    iget v5, v4, Lo/P;->a:I

    .line 1813
    .line 1814
    new-array v5, v5, [I

    .line 1815
    .line 1816
    const/4 v15, 0x0

    .line 1817
    invoke-static {v5, v15}, Ljava/util/Arrays;->fill([II)V

    .line 1818
    .line 1819
    .line 1820
    iget v6, v4, Lo/P;->a:I

    .line 1821
    .line 1822
    new-array v6, v6, [Z

    .line 1823
    .line 1824
    new-instance v7, Lo/U;

    .line 1825
    .line 1826
    invoke-direct {v7, v4, v15, v5, v6}, Lo/U;-><init>(Lo/P;Z[I[Z)V

    .line 1827
    .line 1828
    .line 1829
    invoke-virtual {v2, v7}, LS0/C;->a(Ljava/lang/Object;)V

    .line 1830
    .line 1831
    .line 1832
    add-int/lit8 v8, v8, 0x1

    .line 1833
    .line 1834
    goto :goto_42

    .line 1835
    :cond_58
    const/4 v15, 0x0

    .line 1836
    new-instance v3, Lo/V;

    .line 1837
    .line 1838
    invoke-virtual {v2}, LS0/F;->f()LS0/Z;

    .line 1839
    .line 1840
    .line 1841
    move-result-object v2

    .line 1842
    invoke-direct {v3, v2}, Lo/V;-><init>(LS0/Z;)V

    .line 1843
    .line 1844
    .line 1845
    new-instance v2, LO/x;

    .line 1846
    .line 1847
    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1848
    .line 1849
    check-cast v4, [Lv/g0;

    .line 1850
    .line 1851
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1852
    .line 1853
    check-cast v0, [LO/t;

    .line 1854
    .line 1855
    invoke-direct {v2, v4, v0, v3, v9}, LO/x;-><init>([Lv/g0;[LO/t;Lo/V;Ljava/lang/Object;)V

    .line 1856
    .line 1857
    .line 1858
    move v8, v15

    .line 1859
    :goto_43
    iget v0, v2, LO/x;->a:I

    .line 1860
    .line 1861
    if-ge v8, v0, :cond_5d

    .line 1862
    .line 1863
    invoke-virtual {v2, v8}, LO/x;->b(I)Z

    .line 1864
    .line 1865
    .line 1866
    move-result v0

    .line 1867
    if-eqz v0, :cond_5b

    .line 1868
    .line 1869
    iget-object v0, v2, LO/x;->c:[LO/t;

    .line 1870
    .line 1871
    aget-object v0, v0, v8

    .line 1872
    .line 1873
    if-nez v0, :cond_5a

    .line 1874
    .line 1875
    iget-object v0, v1, Lv/O;->j:[Lv/f;

    .line 1876
    .line 1877
    aget-object v0, v0, v8

    .line 1878
    .line 1879
    iget v0, v0, Lv/f;->k:I

    .line 1880
    .line 1881
    const/4 v3, -0x2

    .line 1882
    if-ne v0, v3, :cond_59

    .line 1883
    .line 1884
    goto :goto_44

    .line 1885
    :cond_59
    move v6, v15

    .line 1886
    goto :goto_45

    .line 1887
    :cond_5a
    const/4 v3, -0x2

    .line 1888
    :goto_44
    move/from16 v6, v17

    .line 1889
    .line 1890
    :goto_45
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 1891
    .line 1892
    .line 1893
    goto :goto_47

    .line 1894
    :cond_5b
    const/4 v3, -0x2

    .line 1895
    iget-object v0, v2, LO/x;->c:[LO/t;

    .line 1896
    .line 1897
    aget-object v0, v0, v8

    .line 1898
    .line 1899
    if-nez v0, :cond_5c

    .line 1900
    .line 1901
    move/from16 v6, v17

    .line 1902
    .line 1903
    goto :goto_46

    .line 1904
    :cond_5c
    move v6, v15

    .line 1905
    :goto_46
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 1906
    .line 1907
    .line 1908
    :goto_47
    add-int/lit8 v8, v8, 0x1

    .line 1909
    .line 1910
    goto :goto_43

    .line 1911
    :cond_5d
    iget-object v0, v2, LO/x;->c:[LO/t;

    .line 1912
    .line 1913
    array-length v3, v0

    .line 1914
    move v8, v15

    .line 1915
    :goto_48
    if-ge v8, v3, :cond_5f

    .line 1916
    .line 1917
    aget-object v4, v0, v8

    .line 1918
    .line 1919
    move/from16 v5, p1

    .line 1920
    .line 1921
    if-eqz v4, :cond_5e

    .line 1922
    .line 1923
    invoke-interface {v4, v5}, LO/t;->p(F)V

    .line 1924
    .line 1925
    .line 1926
    move/from16 v6, p3

    .line 1927
    .line 1928
    invoke-interface {v4, v6}, LO/t;->b(Z)V

    .line 1929
    .line 1930
    .line 1931
    goto :goto_49

    .line 1932
    :cond_5e
    move/from16 v6, p3

    .line 1933
    .line 1934
    :goto_49
    add-int/lit8 v8, v8, 0x1

    .line 1935
    .line 1936
    goto :goto_48

    .line 1937
    :cond_5f
    return-object v2

    .line 1938
    :goto_4a
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1939
    throw v0
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, Lv/O;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LL/d;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lv/O;->g:Lv/P;

    .line 8
    .line 9
    iget-wide v1, v1, Lv/P;->d:J

    .line 10
    .line 11
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long v3, v1, v3

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    const-wide/high16 v1, -0x8000000000000000L

    .line 21
    .line 22
    :cond_0
    check-cast v0, LL/d;

    .line 23
    .line 24
    const-wide/16 v3, 0x0

    .line 25
    .line 26
    iput-wide v3, v0, LL/d;->n:J

    .line 27
    .line 28
    iput-wide v1, v0, LL/d;->o:J

    .line 29
    .line 30
    :cond_1
    return-void
.end method
