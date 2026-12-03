.class public final LM/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/c0;
.implements LL/e0;
.implements LP/j;
.implements LP/m;


# instance fields
.field public A:LM/i;

.field public B:J

.field public C:J

.field public D:I

.field public E:LM/a;

.field public F:Z

.field public G:Z

.field public H:Z

.field public final j:I

.field public final k:[I

.field public final l:[Lo/n;

.field public final m:[Z

.field public final n:LM/k;

.field public final o:Ljava/lang/Object;

.field public final p:LA/f;

.field public final q:LB/k;

.field public final r:LP/p;

.field public final s:LM/d;

.field public final t:Ljava/util/ArrayList;

.field public final u:Ljava/util/List;

.field public final v:LL/b0;

.field public final w:[LL/b0;

.field public final x:LC/d;

.field public y:LM/f;

.field public z:Lo/n;


# direct methods
.method public constructor <init>(I[I[Lo/n;LM/k;LL/d0;LP/e;JLA/j;LA/f;LB/k;LA/f;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LM/j;->j:I

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    new-array p2, v0, [I

    .line 10
    .line 11
    :cond_0
    iput-object p2, p0, LM/j;->k:[I

    .line 12
    .line 13
    if-nez p3, :cond_1

    .line 14
    .line 15
    new-array p3, v0, [Lo/n;

    .line 16
    .line 17
    :cond_1
    iput-object p3, p0, LM/j;->l:[Lo/n;

    .line 18
    .line 19
    iput-object p4, p0, LM/j;->n:LM/k;

    .line 20
    .line 21
    iput-object p5, p0, LM/j;->o:Ljava/lang/Object;

    .line 22
    .line 23
    iput-object p12, p0, LM/j;->p:LA/f;

    .line 24
    .line 25
    iput-object p11, p0, LM/j;->q:LB/k;

    .line 26
    .line 27
    iput-boolean p13, p0, LM/j;->F:Z

    .line 28
    .line 29
    new-instance p3, LP/p;

    .line 30
    .line 31
    const-string p4, "ChunkSampleStream"

    .line 32
    .line 33
    invoke-direct {p3, p4}, LP/p;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iput-object p3, p0, LM/j;->r:LP/p;

    .line 37
    .line 38
    new-instance p3, LM/d;

    .line 39
    .line 40
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p3, p0, LM/j;->s:LM/d;

    .line 44
    .line 45
    new-instance p3, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object p3, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    iput-object p3, p0, LM/j;->u:Ljava/util/List;

    .line 57
    .line 58
    array-length p2, p2

    .line 59
    new-array p3, p2, [LL/b0;

    .line 60
    .line 61
    iput-object p3, p0, LM/j;->w:[LL/b0;

    .line 62
    .line 63
    new-array p3, p2, [Z

    .line 64
    .line 65
    iput-object p3, p0, LM/j;->m:[Z

    .line 66
    .line 67
    add-int/lit8 p3, p2, 0x1

    .line 68
    .line 69
    new-array p4, p3, [I

    .line 70
    .line 71
    new-array p3, p3, [LL/b0;

    .line 72
    .line 73
    new-instance p5, LL/b0;

    .line 74
    .line 75
    invoke-virtual {p9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    invoke-direct {p5, p6, p9, p10}, LL/b0;-><init>(LP/e;LA/j;LA/f;)V

    .line 79
    .line 80
    .line 81
    iput-object p5, p0, LM/j;->v:LL/b0;

    .line 82
    .line 83
    aput p1, p4, v0

    .line 84
    .line 85
    aput-object p5, p3, v0

    .line 86
    .line 87
    :goto_0
    if-ge v0, p2, :cond_2

    .line 88
    .line 89
    new-instance p1, LL/b0;

    .line 90
    .line 91
    const/4 p5, 0x0

    .line 92
    invoke-direct {p1, p6, p5, p5}, LL/b0;-><init>(LP/e;LA/j;LA/f;)V

    .line 93
    .line 94
    .line 95
    iget-object p5, p0, LM/j;->w:[LL/b0;

    .line 96
    .line 97
    aput-object p1, p5, v0

    .line 98
    .line 99
    add-int/lit8 p5, v0, 0x1

    .line 100
    .line 101
    aput-object p1, p3, p5

    .line 102
    .line 103
    iget-object p1, p0, LM/j;->k:[I

    .line 104
    .line 105
    aget p1, p1, v0

    .line 106
    .line 107
    aput p1, p4, p5

    .line 108
    .line 109
    move v0, p5

    .line 110
    goto :goto_0

    .line 111
    :cond_2
    new-instance p1, LC/d;

    .line 112
    .line 113
    const/16 p2, 0x9

    .line 114
    .line 115
    invoke-direct {p1, p2, p4, p3}, LC/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, LM/j;->x:LC/d;

    .line 119
    .line 120
    iput-wide p7, p0, LM/j;->B:J

    .line 121
    .line 122
    iput-wide p7, p0, LM/j;->C:J

    .line 123
    .line 124
    return-void
.end method


# virtual methods
.method public final A(II)I
    .locals 2

    .line 1
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    iget-object v0, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge p2, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LM/a;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, LM/a;->c(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-le v0, p1, :cond_0

    .line 23
    .line 24
    add-int/lit8 p2, p2, -0x1

    .line 25
    .line 26
    return p2

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-int/lit8 p1, p1, -0x1

    .line 32
    .line 33
    return p1
.end method

.method public final B(Ly/b;)V
    .locals 6

    .line 1
    iput-object p1, p0, LM/j;->A:LM/i;

    .line 2
    .line 3
    iget-object p1, p0, LM/j;->v:LL/b0;

    .line 4
    .line 5
    invoke-virtual {p1}, LL/b0;->g()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, LL/b0;->h:LA/c;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v2, p1, LL/b0;->e:LA/f;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, LA/c;->J(LA/f;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p1, LL/b0;->h:LA/c;

    .line 19
    .line 20
    iput-object v1, p1, LL/b0;->g:Lo/n;

    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, LM/j;->w:[LL/b0;

    .line 23
    .line 24
    array-length v0, p1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v0, :cond_2

    .line 27
    .line 28
    aget-object v3, p1, v2

    .line 29
    .line 30
    invoke-virtual {v3}, LL/b0;->g()V

    .line 31
    .line 32
    .line 33
    iget-object v4, v3, LL/b0;->h:LA/c;

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    iget-object v5, v3, LL/b0;->e:LA/f;

    .line 38
    .line 39
    invoke-virtual {v4, v5}, LA/c;->J(LA/f;)V

    .line 40
    .line 41
    .line 42
    iput-object v1, v3, LL/b0;->h:LA/c;

    .line 43
    .line 44
    iput-object v1, v3, LL/b0;->g:Lo/n;

    .line 45
    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object p1, p0, LM/j;->r:LP/p;

    .line 50
    .line 51
    invoke-virtual {p1, p0}, LP/p;->e(LP/m;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final C(J)V
    .locals 10

    .line 1
    iput-wide p1, p0, LM/j;->C:J

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, LM/j;->F:Z

    .line 5
    .line 6
    invoke-virtual {p0}, LM/j;->y()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput-wide p1, p0, LM/j;->B:J

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    move v1, v0

    .line 16
    :goto_0
    iget-object v2, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x0

    .line 23
    if-ge v1, v3, :cond_3

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, LM/a;

    .line 30
    .line 31
    iget-wide v5, v3, LM/f;->p:J

    .line 32
    .line 33
    cmp-long v5, v5, p1

    .line 34
    .line 35
    if-nez v5, :cond_1

    .line 36
    .line 37
    iget-wide v6, v3, LM/a;->t:J

    .line 38
    .line 39
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    cmp-long v6, v6, v8

    .line 45
    .line 46
    if-nez v6, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    if-lez v5, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    :goto_1
    move-object v3, v4

    .line 56
    :goto_2
    iget-object v1, p0, LM/j;->v:LL/b0;

    .line 57
    .line 58
    const/4 v5, 0x1

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3, v0}, LM/a;->c(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {v1, v3}, LL/b0;->z(I)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    invoke-virtual {p0}, LM/j;->g()J

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    cmp-long v3, p1, v6

    .line 75
    .line 76
    if-gez v3, :cond_5

    .line 77
    .line 78
    move v3, v5

    .line 79
    goto :goto_3

    .line 80
    :cond_5
    move v3, v0

    .line 81
    :goto_3
    invoke-virtual {v1, p1, p2, v3}, LL/b0;->A(JZ)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    :goto_4
    iget-object v6, p0, LM/j;->w:[LL/b0;

    .line 86
    .line 87
    if-eqz v3, :cond_6

    .line 88
    .line 89
    invoke-virtual {v1}, LL/b0;->n()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-virtual {p0, v1, v0}, LM/j;->A(II)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    iput v1, p0, LM/j;->D:I

    .line 98
    .line 99
    array-length v1, v6

    .line 100
    :goto_5
    if-ge v0, v1, :cond_9

    .line 101
    .line 102
    aget-object v2, v6, v0

    .line 103
    .line 104
    invoke-virtual {v2, p1, p2, v5}, LL/b0;->A(JZ)Z

    .line 105
    .line 106
    .line 107
    add-int/lit8 v0, v0, 0x1

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    iput-wide p1, p0, LM/j;->B:J

    .line 111
    .line 112
    iput-boolean v0, p0, LM/j;->H:Z

    .line 113
    .line 114
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 115
    .line 116
    .line 117
    iput v0, p0, LM/j;->D:I

    .line 118
    .line 119
    iget-object p1, p0, LM/j;->r:LP/p;

    .line 120
    .line 121
    invoke-virtual {p1}, LP/p;->d()Z

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    if-eqz p2, :cond_8

    .line 126
    .line 127
    invoke-virtual {v1}, LL/b0;->g()V

    .line 128
    .line 129
    .line 130
    array-length p2, v6

    .line 131
    :goto_6
    if-ge v0, p2, :cond_7

    .line 132
    .line 133
    aget-object v1, v6, v0

    .line 134
    .line 135
    invoke-virtual {v1}, LL/b0;->g()V

    .line 136
    .line 137
    .line 138
    add-int/lit8 v0, v0, 0x1

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :cond_7
    invoke-virtual {p1}, LP/p;->b()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_8
    iput-object v4, p1, LP/p;->l:Ljava/io/IOException;

    .line 146
    .line 147
    invoke-virtual {v1, v0}, LL/b0;->y(Z)V

    .line 148
    .line 149
    .line 150
    array-length p1, v6

    .line 151
    move p2, v0

    .line 152
    :goto_7
    if-ge p2, p1, :cond_9

    .line 153
    .line 154
    aget-object v1, v6, p2

    .line 155
    .line 156
    invoke-virtual {v1, v0}, LL/b0;->y(Z)V

    .line 157
    .line 158
    .line 159
    add-int/lit8 p2, p2, 0x1

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_9
    return-void
.end method

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LM/j;->r:LP/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LP/p;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LM/j;->v:LL/b0;

    .line 7
    .line 8
    invoke-virtual {v1}, LL/b0;->t()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LP/p;->d()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LM/j;->n:LM/k;

    .line 18
    .line 19
    invoke-interface {v0}, LM/k;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final c(LP/l;JJLjava/io/IOException;I)LA0/g;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LM/f;

    .line 6
    .line 7
    iget-object v2, v1, LM/f;->r:Lt/y;

    .line 8
    .line 9
    iget-wide v2, v2, Lt/y;->k:J

    .line 10
    .line 11
    instance-of v4, v1, LM/a;

    .line 12
    .line 13
    iget-object v5, v0, LM/j;->t:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/4 v7, 0x1

    .line 20
    sub-int/2addr v6, v7

    .line 21
    const-wide/16 v8, 0x0

    .line 22
    .line 23
    cmp-long v2, v2, v8

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v6}, LM/j;->x(I)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v2, v3

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    move v2, v7

    .line 40
    :goto_1
    new-instance v9, LL/u;

    .line 41
    .line 42
    iget-object v8, v1, LM/f;->r:Lt/y;

    .line 43
    .line 44
    iget-object v8, v8, Lt/y;->l:Landroid/net/Uri;

    .line 45
    .line 46
    move-wide/from16 v10, p4

    .line 47
    .line 48
    invoke-direct {v9, v10, v11}, LL/u;-><init>(J)V

    .line 49
    .line 50
    .line 51
    iget-wide v10, v1, LM/f;->p:J

    .line 52
    .line 53
    invoke-static {v10, v11}, Lr/w;->V(J)J

    .line 54
    .line 55
    .line 56
    iget-wide v10, v1, LM/f;->q:J

    .line 57
    .line 58
    invoke-static {v10, v11}, Lr/w;->V(J)J

    .line 59
    .line 60
    .line 61
    new-instance v8, LE/B;

    .line 62
    .line 63
    move-object/from16 v10, p6

    .line 64
    .line 65
    move/from16 v11, p7

    .line 66
    .line 67
    invoke-direct {v8, v10, v11}, LE/B;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    iget-object v11, v0, LM/j;->n:LM/k;

    .line 71
    .line 72
    iget-object v12, v0, LM/j;->q:LB/k;

    .line 73
    .line 74
    invoke-interface {v11, v1, v2, v8, v12}, LM/k;->f(LM/f;ZLE/B;LB/k;)Z

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    const/4 v13, 0x0

    .line 79
    if-eqz v11, :cond_5

    .line 80
    .line 81
    if-eqz v2, :cond_4

    .line 82
    .line 83
    if-eqz v4, :cond_3

    .line 84
    .line 85
    invoke-virtual {v0, v6}, LM/j;->r(I)LM/a;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-ne v2, v1, :cond_2

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    move v7, v3

    .line 93
    :goto_2
    invoke-static {v7}, Lr/k;->g(Z)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 101
    .line 102
    iget-wide v4, v0, LM/j;->C:J

    .line 103
    .line 104
    iput-wide v4, v0, LM/j;->B:J

    .line 105
    .line 106
    :cond_3
    sget-object v2, LP/p;->n:LA0/g;

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    const-string v2, "ChunkSampleStream"

    .line 110
    .line 111
    const-string v4, "Ignoring attempt to cancel non-cancelable load."

    .line 112
    .line 113
    invoke-static {v2, v4}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_5
    move-object v2, v13

    .line 117
    :goto_3
    if-nez v2, :cond_7

    .line 118
    .line 119
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-static {v8}, LB/k;->I(LE/B;)J

    .line 123
    .line 124
    .line 125
    move-result-wide v4

    .line 126
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    cmp-long v2, v4, v6

    .line 132
    .line 133
    if-eqz v2, :cond_6

    .line 134
    .line 135
    new-instance v2, LA0/g;

    .line 136
    .line 137
    const/4 v6, 0x0

    .line 138
    invoke-direct {v2, v3, v4, v5, v6}, LA0/g;-><init>(IJZ)V

    .line 139
    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_6
    sget-object v2, LP/p;->o:LA0/g;

    .line 143
    .line 144
    :cond_7
    :goto_4
    invoke-virtual {v2}, LA0/g;->a()Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    xor-int/lit8 v20, v3, 0x1

    .line 149
    .line 150
    iget v10, v1, LM/f;->l:I

    .line 151
    .line 152
    move-object v4, v12

    .line 153
    iget-object v12, v1, LM/f;->m:Lo/n;

    .line 154
    .line 155
    move-object v5, v13

    .line 156
    iget v13, v1, LM/f;->n:I

    .line 157
    .line 158
    iget-object v14, v1, LM/f;->o:Ljava/lang/Object;

    .line 159
    .line 160
    iget-wide v6, v1, LM/f;->p:J

    .line 161
    .line 162
    move-wide v15, v6

    .line 163
    iget-wide v5, v1, LM/f;->q:J

    .line 164
    .line 165
    iget-object v8, v0, LM/j;->p:LA/f;

    .line 166
    .line 167
    iget v11, v0, LM/j;->j:I

    .line 168
    .line 169
    move-object/from16 v19, p6

    .line 170
    .line 171
    move-wide/from16 v17, v5

    .line 172
    .line 173
    const/4 v5, 0x0

    .line 174
    invoke-virtual/range {v8 .. v20}, LA/f;->f(LL/u;IILo/n;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 175
    .line 176
    .line 177
    if-nez v3, :cond_8

    .line 178
    .line 179
    iput-object v5, v0, LM/j;->y:LM/f;

    .line 180
    .line 181
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    iget-object v1, v0, LM/j;->o:Ljava/lang/Object;

    .line 185
    .line 186
    invoke-interface {v1, v0}, LL/d0;->s(LL/e0;)V

    .line 187
    .line 188
    .line 189
    :cond_8
    return-object v2
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LM/j;->r:LP/p;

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
    iget-object v0, p0, LM/j;->v:LL/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/b0;->x()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM/j;->w:[LL/b0;

    .line 7
    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    .line 12
    aget-object v3, v0, v2

    .line 13
    .line 14
    invoke-virtual {v3}, LL/b0;->x()V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, LM/j;->n:LM/k;

    .line 21
    .line 22
    invoke-interface {v0}, LM/k;->release()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LM/j;->A:LM/i;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    check-cast v0, Ly/b;

    .line 30
    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    iget-object v1, v0, Ly/b;->w:Ljava/util/IdentityHashMap;

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ly/m;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v1, v1, Ly/m;->a:LL/b0;

    .line 43
    .line 44
    invoke-virtual {v1}, LL/b0;->x()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    :cond_1
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw v1

    .line 52
    :cond_2
    return-void
.end method

.method public final g()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LM/j;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, LM/j;->B:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, LM/j;->H:Z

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
    invoke-virtual {p0}, LM/j;->w()LM/a;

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

.method public final j()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LM/j;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LM/j;->v:LL/b0;

    .line 8
    .line 9
    iget-boolean v1, p0, LM/j;->H:Z

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LL/b0;->r(Z)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final k(Ll1/n;Lu/f;I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, LM/j;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LM/j;->E:LM/a;

    .line 9
    .line 10
    iget-object v1, p0, LM/j;->v:LL/b0;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2}, LM/a;->c(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {v1}, LL/b0;->n()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-gt v0, v2, :cond_1

    .line 24
    .line 25
    :goto_0
    const/4 p1, -0x3

    .line 26
    return p1

    .line 27
    :cond_1
    invoke-virtual {p0}, LM/j;->z()V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, LM/j;->H:Z

    .line 31
    .line 32
    invoke-virtual {v1, p1, p2, p3, v0}, LL/b0;->w(Ll1/n;Lu/f;IZ)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method public final l(LP/l;JJ)V
    .locals 12

    .line 1
    check-cast p1, LM/f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LM/j;->y:LM/f;

    .line 5
    .line 6
    iget-object v0, p0, LM/j;->n:LM/k;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LM/k;->c(LM/f;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, LL/u;

    .line 12
    .line 13
    iget-wide v0, p1, LM/f;->j:J

    .line 14
    .line 15
    iget-object v0, p1, LM/f;->r:Lt/y;

    .line 16
    .line 17
    iget-object v0, v0, Lt/y;->l:Landroid/net/Uri;

    .line 18
    .line 19
    move-wide/from16 v0, p4

    .line 20
    .line 21
    invoke-direct {v2, v0, v1}, LL/u;-><init>(J)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LM/j;->q:LB/k;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget v3, p1, LM/f;->l:I

    .line 30
    .line 31
    iget-object v5, p1, LM/f;->m:Lo/n;

    .line 32
    .line 33
    iget v6, p1, LM/f;->n:I

    .line 34
    .line 35
    iget-object v7, p1, LM/f;->o:Ljava/lang/Object;

    .line 36
    .line 37
    iget-wide v8, p1, LM/f;->p:J

    .line 38
    .line 39
    iget-wide v10, p1, LM/f;->q:J

    .line 40
    .line 41
    iget-object v1, p0, LM/j;->p:LA/f;

    .line 42
    .line 43
    iget v4, p0, LM/j;->j:I

    .line 44
    .line 45
    invoke-virtual/range {v1 .. v11}, LA/f;->e(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LM/j;->o:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-interface {p1, p0}, LL/d0;->s(LL/e0;)V

    .line 51
    .line 52
    .line 53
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
    iput-object v0, p0, LM/j;->y:LM/f;

    .line 5
    .line 6
    iput-object v0, p0, LM/j;->E:LM/a;

    .line 7
    .line 8
    new-instance v2, LL/u;

    .line 9
    .line 10
    iget-wide v0, p1, LM/f;->j:J

    .line 11
    .line 12
    iget-object v0, p1, LM/f;->r:Lt/y;

    .line 13
    .line 14
    iget-object v0, v0, Lt/y;->l:Landroid/net/Uri;

    .line 15
    .line 16
    move-wide/from16 v0, p4

    .line 17
    .line 18
    invoke-direct {v2, v0, v1}, LL/u;-><init>(J)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LM/j;->q:LB/k;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget v3, p1, LM/f;->l:I

    .line 27
    .line 28
    iget-object v5, p1, LM/f;->m:Lo/n;

    .line 29
    .line 30
    iget v6, p1, LM/f;->n:I

    .line 31
    .line 32
    iget-object v7, p1, LM/f;->o:Ljava/lang/Object;

    .line 33
    .line 34
    iget-wide v8, p1, LM/f;->p:J

    .line 35
    .line 36
    iget-wide v10, p1, LM/f;->q:J

    .line 37
    .line 38
    iget-object v1, p0, LM/j;->p:LA/f;

    .line 39
    .line 40
    iget v4, p0, LM/j;->j:I

    .line 41
    .line 42
    invoke-virtual/range {v1 .. v11}, LA/f;->c(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 43
    .line 44
    .line 45
    if-nez p6, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, LM/j;->y()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    iget-object p1, p0, LM/j;->v:LL/b0;

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    invoke-virtual {p1, v0}, LL/b0;->y(Z)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LM/j;->w:[LL/b0;

    .line 60
    .line 61
    array-length v1, p1

    .line 62
    move v2, v0

    .line 63
    :goto_0
    if-ge v2, v1, :cond_1

    .line 64
    .line 65
    aget-object v3, p1, v2

    .line 66
    .line 67
    invoke-virtual {v3, v0}, LL/b0;->y(Z)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    instance-of p1, p1, LM/a;

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    iget-object p1, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    add-int/lit8 v0, v0, -0x1

    .line 84
    .line 85
    invoke-virtual {p0, v0}, LM/j;->r(I)LM/a;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_1

    .line 93
    .line 94
    iget-wide v0, p0, LM/j;->C:J

    .line 95
    .line 96
    iput-wide v0, p0, LM/j;->B:J

    .line 97
    .line 98
    :cond_1
    iget-object p1, p0, LM/j;->o:Ljava/lang/Object;

    .line 99
    .line 100
    invoke-interface {p1, p0}, LL/d0;->s(LL/e0;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-void
.end method

.method public final o(Lv/M;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LM/j;->H:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_a

    .line 7
    .line 8
    iget-object v1, v0, LM/j;->r:LP/p;

    .line 9
    .line 10
    invoke-virtual {v1}, LP/p;->d()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_a

    .line 15
    .line 16
    invoke-virtual {v1}, LP/p;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    invoke-virtual {v0}, LM/j;->y()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 31
    .line 32
    iget-wide v5, v0, LM/j;->B:J

    .line 33
    .line 34
    :goto_0
    move-object v11, v4

    .line 35
    move-wide v9, v5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v0}, LM/j;->w()LM/a;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    iget-wide v5, v4, LM/f;->q:J

    .line 42
    .line 43
    iget-object v4, v0, LM/j;->u:Ljava/util/List;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-object v7, v0, LM/j;->n:LM/k;

    .line 47
    .line 48
    iget-object v12, v0, LM/j;->s:LM/d;

    .line 49
    .line 50
    move-object/from16 v8, p1

    .line 51
    .line 52
    invoke-interface/range {v7 .. v12}, LM/k;->g(Lv/M;JLjava/util/List;LM/d;)V

    .line 53
    .line 54
    .line 55
    iget-object v4, v0, LM/j;->s:LM/d;

    .line 56
    .line 57
    iget-boolean v5, v4, LM/d;->a:Z

    .line 58
    .line 59
    iget-object v6, v4, LM/d;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v6, LM/f;

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    iput-object v7, v4, LM/d;->b:Ljava/lang/Object;

    .line 65
    .line 66
    iput-boolean v2, v4, LM/d;->a:Z

    .line 67
    .line 68
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    const/4 v4, 0x1

    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    iput-wide v7, v0, LM/j;->B:J

    .line 77
    .line 78
    iput-boolean v4, v0, LM/j;->H:Z

    .line 79
    .line 80
    return v4

    .line 81
    :cond_2
    if-nez v6, :cond_3

    .line 82
    .line 83
    goto/16 :goto_5

    .line 84
    .line 85
    :cond_3
    iput-object v6, v0, LM/j;->y:LM/f;

    .line 86
    .line 87
    instance-of v5, v6, LM/a;

    .line 88
    .line 89
    iget-object v9, v0, LM/j;->x:LC/d;

    .line 90
    .line 91
    if-eqz v5, :cond_8

    .line 92
    .line 93
    move-object v5, v6

    .line 94
    check-cast v5, LM/a;

    .line 95
    .line 96
    if-eqz v3, :cond_6

    .line 97
    .line 98
    iget-wide v10, v5, LM/f;->p:J

    .line 99
    .line 100
    iget-wide v12, v0, LM/j;->B:J

    .line 101
    .line 102
    cmp-long v3, v10, v12

    .line 103
    .line 104
    if-gez v3, :cond_5

    .line 105
    .line 106
    iget-object v3, v0, LM/j;->v:LL/b0;

    .line 107
    .line 108
    iput-wide v12, v3, LL/b0;->t:J

    .line 109
    .line 110
    iget-object v3, v0, LM/j;->w:[LL/b0;

    .line 111
    .line 112
    array-length v10, v3

    .line 113
    move v11, v2

    .line 114
    :goto_2
    if-ge v11, v10, :cond_4

    .line 115
    .line 116
    aget-object v12, v3, v11

    .line 117
    .line 118
    iget-wide v13, v0, LM/j;->B:J

    .line 119
    .line 120
    iput-wide v13, v12, LL/b0;->t:J

    .line 121
    .line 122
    add-int/lit8 v11, v11, 0x1

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_4
    iget-boolean v3, v0, LM/j;->F:Z

    .line 126
    .line 127
    if-eqz v3, :cond_5

    .line 128
    .line 129
    iget-object v3, v5, LM/f;->m:Lo/n;

    .line 130
    .line 131
    iget-object v10, v3, Lo/n;->n:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v3, v3, Lo/n;->k:Ljava/lang/String;

    .line 134
    .line 135
    invoke-static {v10, v3}, Lo/C;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    xor-int/2addr v3, v4

    .line 140
    iput-boolean v3, v0, LM/j;->G:Z

    .line 141
    .line 142
    :cond_5
    iput-boolean v2, v0, LM/j;->F:Z

    .line 143
    .line 144
    iput-wide v7, v0, LM/j;->B:J

    .line 145
    .line 146
    :cond_6
    iput-object v9, v5, LM/a;->v:LC/d;

    .line 147
    .line 148
    iget-object v3, v9, LC/d;->l:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v3, [LL/b0;

    .line 151
    .line 152
    array-length v7, v3

    .line 153
    new-array v7, v7, [I

    .line 154
    .line 155
    :goto_3
    array-length v8, v3

    .line 156
    if-ge v2, v8, :cond_7

    .line 157
    .line 158
    aget-object v8, v3, v2

    .line 159
    .line 160
    iget v9, v8, LL/b0;->q:I

    .line 161
    .line 162
    iget v8, v8, LL/b0;->p:I

    .line 163
    .line 164
    add-int/2addr v9, v8

    .line 165
    aput v9, v7, v2

    .line 166
    .line 167
    add-int/lit8 v2, v2, 0x1

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    iput-object v7, v5, LM/a;->w:[I

    .line 171
    .line 172
    iget-object v2, v0, LM/j;->t:Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_8
    instance-of v2, v6, LM/m;

    .line 179
    .line 180
    if-eqz v2, :cond_9

    .line 181
    .line 182
    move-object v2, v6

    .line 183
    check-cast v2, LM/m;

    .line 184
    .line 185
    iput-object v9, v2, LM/m;->t:LC/d;

    .line 186
    .line 187
    :cond_9
    :goto_4
    iget-object v2, v0, LM/j;->q:LB/k;

    .line 188
    .line 189
    iget v3, v6, LM/f;->l:I

    .line 190
    .line 191
    invoke-virtual {v2, v3}, LB/k;->H(I)I

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    invoke-virtual {v1, v6, v0, v2}, LP/p;->f(LP/l;LP/j;I)J

    .line 196
    .line 197
    .line 198
    new-instance v8, LL/u;

    .line 199
    .line 200
    iget-object v1, v6, LM/f;->k:Lt/k;

    .line 201
    .line 202
    invoke-direct {v8, v1}, LL/u;-><init>(Lt/k;)V

    .line 203
    .line 204
    .line 205
    iget v9, v6, LM/f;->l:I

    .line 206
    .line 207
    iget-object v11, v6, LM/f;->m:Lo/n;

    .line 208
    .line 209
    iget v12, v6, LM/f;->n:I

    .line 210
    .line 211
    iget-object v13, v6, LM/f;->o:Ljava/lang/Object;

    .line 212
    .line 213
    iget-wide v14, v6, LM/f;->p:J

    .line 214
    .line 215
    iget-wide v1, v6, LM/f;->q:J

    .line 216
    .line 217
    iget-object v7, v0, LM/j;->p:LA/f;

    .line 218
    .line 219
    iget v10, v0, LM/j;->j:I

    .line 220
    .line 221
    move-wide/from16 v16, v1

    .line 222
    .line 223
    invoke-virtual/range {v7 .. v17}, LA/f;->h(LL/u;IILo/n;ILjava/lang/Object;JJ)V

    .line 224
    .line 225
    .line 226
    return v4

    .line 227
    :cond_a
    :goto_5
    return v2
.end method

.method public final p()J
    .locals 5

    .line 1
    iget-boolean v0, p0, LM/j;->H:Z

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
    invoke-virtual {p0}, LM/j;->y()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-wide v0, p0, LM/j;->B:J

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    iget-wide v0, p0, LM/j;->C:J

    .line 18
    .line 19
    invoke-virtual {p0}, LM/j;->w()LM/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, LM/n;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v2, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    if-le v3, v4, :cond_3

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/lit8 v3, v3, -0x2

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, LM/a;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/4 v2, 0x0

    .line 53
    :goto_0
    if-eqz v2, :cond_4

    .line 54
    .line 55
    iget-wide v2, v2, LM/f;->q:J

    .line 56
    .line 57
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    :cond_4
    iget-object v2, p0, LM/j;->v:LL/b0;

    .line 62
    .line 63
    invoke-virtual {v2}, LL/b0;->l()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    return-wide v0
.end method

.method public final r(I)LM/a;
    .locals 3

    .line 1
    iget-object v0, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LM/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v0, p1, v2}, Lr/w;->O(Ljava/util/ArrayList;II)V

    .line 14
    .line 15
    .line 16
    iget p1, p0, LM/j;->D:I

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, LM/j;->D:I

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-virtual {v1, p1}, LM/a;->c(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v2, p0, LM/j;->v:LL/b0;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, LL/b0;->i(I)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, LM/j;->w:[LL/b0;

    .line 39
    .line 40
    array-length v2, v0

    .line 41
    if-ge p1, v2, :cond_0

    .line 42
    .line 43
    aget-object v0, v0, p1

    .line 44
    .line 45
    add-int/lit8 p1, p1, 0x1

    .line 46
    .line 47
    invoke-virtual {v1, p1}, LM/a;->c(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v0, v2}, LL/b0;->i(I)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    return-object v1
.end method

.method public final s(J)I
    .locals 3

    .line 1
    invoke-virtual {p0}, LM/j;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p0, LM/j;->H:Z

    .line 10
    .line 11
    iget-object v2, p0, LM/j;->v:LL/b0;

    .line 12
    .line 13
    invoke-virtual {v2, p1, p2, v0}, LL/b0;->p(JZ)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, LM/j;->E:LM/a;

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p2, v1}, LM/a;->c(I)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-virtual {v2}, LL/b0;->n()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sub-int/2addr p2, v0

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :cond_1
    invoke-virtual {v2, p1}, LL/b0;->B(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, LM/j;->z()V

    .line 38
    .line 39
    .line 40
    return p1
.end method

.method public final u(J)V
    .locals 5

    .line 1
    invoke-virtual {p0}, LM/j;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-object v0, p0, LM/j;->v:LL/b0;

    .line 9
    .line 10
    iget v1, v0, LL/b0;->q:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, p1, p2, v2}, LL/b0;->f(JZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LM/j;->v:LL/b0;

    .line 17
    .line 18
    iget p2, p1, LL/b0;->q:I

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    if-le p2, v1, :cond_2

    .line 22
    .line 23
    monitor-enter p1

    .line 24
    :try_start_0
    iget v1, p1, LL/b0;->p:I

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    const-wide/high16 v1, -0x8000000000000000L

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v1, p1, LL/b0;->n:[J

    .line 32
    .line 33
    iget v2, p1, LL/b0;->r:I

    .line 34
    .line 35
    aget-wide v2, v1, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    move-wide v1, v2

    .line 38
    :goto_0
    monitor-exit p1

    .line 39
    move p1, v0

    .line 40
    :goto_1
    iget-object v3, p0, LM/j;->w:[LL/b0;

    .line 41
    .line 42
    array-length v4, v3

    .line 43
    if-ge p1, v4, :cond_2

    .line 44
    .line 45
    aget-object v3, v3, p1

    .line 46
    .line 47
    iget-object v4, p0, LM/j;->m:[Z

    .line 48
    .line 49
    aget-boolean v4, v4, p1

    .line 50
    .line 51
    invoke-virtual {v3, v1, v2, v4}, LL/b0;->f(JZ)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 p1, p1, 0x1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p2

    .line 58
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    throw p2

    .line 60
    :cond_2
    invoke-virtual {p0, p2, v0}, LM/j;->A(II)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iget p2, p0, LM/j;->D:I

    .line 65
    .line 66
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-lez p1, :cond_3

    .line 71
    .line 72
    iget-object p2, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-static {p2, v0, p1}, Lr/w;->O(Ljava/util/ArrayList;II)V

    .line 75
    .line 76
    .line 77
    iget p2, p0, LM/j;->D:I

    .line 78
    .line 79
    sub-int/2addr p2, p1

    .line 80
    iput p2, p0, LM/j;->D:I

    .line 81
    .line 82
    :cond_3
    :goto_2
    return-void
.end method

.method public final v(J)V
    .locals 12

    .line 1
    iget-object v0, p0, LM/j;->r:LP/p;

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
    invoke-virtual {p0}, LM/j;->y()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, LP/p;->d()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, LM/j;->u:Ljava/util/List;

    .line 22
    .line 23
    iget-object v3, p0, LM/j;->n:LM/k;

    .line 24
    .line 25
    iget-object v4, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    iget-object v1, p0, LM/j;->y:LM/f;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    instance-of v5, v1, LM/a;

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    add-int/lit8 v4, v4, -0x1

    .line 43
    .line 44
    invoke-virtual {p0, v4}, LM/j;->x(I)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_1
    invoke-interface {v3, p1, p2, v1, v2}, LM/k;->d(JLM/f;Ljava/util/List;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_7

    .line 57
    .line 58
    invoke-virtual {v0}, LP/p;->b()V

    .line 59
    .line 60
    .line 61
    if-eqz v5, :cond_7

    .line 62
    .line 63
    check-cast v1, LM/a;

    .line 64
    .line 65
    iput-object v1, p0, LM/j;->E:LM/a;

    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    invoke-interface {v3, p1, p2, v2}, LM/k;->e(JLjava/util/List;)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-ge p1, p2, :cond_7

    .line 77
    .line 78
    invoke-virtual {v0}, LP/p;->d()Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    xor-int/lit8 p2, p2, 0x1

    .line 83
    .line 84
    invoke-static {p2}, Lr/k;->g(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    :goto_0
    const/4 v0, -0x1

    .line 92
    if-ge p1, p2, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0, p1}, LM/j;->x(I)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_3

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    move p1, v0

    .line 105
    :goto_1
    if-ne p1, v0, :cond_5

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_5
    invoke-virtual {p0}, LM/j;->w()LM/a;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    iget-wide v0, p2, LM/f;->q:J

    .line 113
    .line 114
    invoke-virtual {p0, p1}, LM/j;->r(I)LM/a;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_6

    .line 123
    .line 124
    iget-wide v2, p0, LM/j;->C:J

    .line 125
    .line 126
    iput-wide v2, p0, LM/j;->B:J

    .line 127
    .line 128
    :cond_6
    const/4 p2, 0x0

    .line 129
    iput-boolean p2, p0, LM/j;->H:Z

    .line 130
    .line 131
    iget-wide p1, p1, LM/f;->p:J

    .line 132
    .line 133
    new-instance v2, LI/g;

    .line 134
    .line 135
    invoke-static {p1, p2}, Lr/w;->V(J)J

    .line 136
    .line 137
    .line 138
    move-result-wide v8

    .line 139
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 140
    .line 141
    .line 142
    move-result-wide v10

    .line 143
    const/4 v3, 0x1

    .line 144
    iget v4, p0, LM/j;->j:I

    .line 145
    .line 146
    const/4 v5, 0x0

    .line 147
    const/4 v6, 0x3

    .line 148
    const/4 v7, 0x0

    .line 149
    invoke-direct/range {v2 .. v11}, LI/g;-><init>(IILo/n;ILjava/lang/Object;JJ)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, LM/j;->p:LA/f;

    .line 153
    .line 154
    iget-object p2, p1, LA/f;->b:LL/C;

    .line 155
    .line 156
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    new-instance v0, LL/E;

    .line 160
    .line 161
    const/4 v1, 0x3

    .line 162
    invoke-direct {v0, p1, p2, v2, v1}, LL/E;-><init>(LA/f;Ljava/lang/Object;LI/g;I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v0}, LA/f;->a(Lr/c;)V

    .line 166
    .line 167
    .line 168
    :cond_7
    :goto_2
    return-void
.end method

.method public final w()LM/a;
    .locals 2

    .line 1
    iget-object v0, p0, LM/j;->t:Ljava/util/ArrayList;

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
    check-cast v0, LM/a;

    .line 14
    .line 15
    return-object v0
.end method

.method public final x(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LM/a;

    .line 8
    .line 9
    iget-object v0, p0, LM/j;->v:LL/b0;

    .line 10
    .line 11
    invoke-virtual {v0}, LL/b0;->n()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1, v1}, LM/a;->c(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-le v0, v2, :cond_0

    .line 22
    .line 23
    return v3

    .line 24
    :cond_0
    move v0, v1

    .line 25
    :cond_1
    iget-object v2, p0, LM/j;->w:[LL/b0;

    .line 26
    .line 27
    array-length v4, v2

    .line 28
    if-ge v0, v4, :cond_2

    .line 29
    .line 30
    aget-object v2, v2, v0

    .line 31
    .line 32
    invoke-virtual {v2}, LL/b0;->n()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    invoke-virtual {p1, v0}, LM/a;->c(I)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-le v2, v4, :cond_1

    .line 43
    .line 44
    return v3

    .line 45
    :cond_2
    return v1
.end method

.method public final y()Z
    .locals 4

    .line 1
    iget-wide v0, p0, LM/j;->B:J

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

.method public final z()V
    .locals 9

    .line 1
    iget-object v0, p0, LM/j;->v:LL/b0;

    .line 2
    .line 3
    invoke-virtual {v0}, LL/b0;->n()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LM/j;->D:I

    .line 8
    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, LM/j;->A(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    :goto_0
    iget v1, p0, LM/j;->D:I

    .line 16
    .line 17
    if-gt v1, v0, :cond_1

    .line 18
    .line 19
    add-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    iput v2, p0, LM/j;->D:I

    .line 22
    .line 23
    iget-object v2, p0, LM/j;->t:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, LM/a;

    .line 30
    .line 31
    iget-object v4, v1, LM/f;->m:Lo/n;

    .line 32
    .line 33
    iget-object v2, p0, LM/j;->z:Lo/n;

    .line 34
    .line 35
    invoke-virtual {v4, v2}, Lo/n;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    iget v5, v1, LM/f;->n:I

    .line 42
    .line 43
    iget-object v6, v1, LM/f;->o:Ljava/lang/Object;

    .line 44
    .line 45
    iget-wide v7, v1, LM/f;->p:J

    .line 46
    .line 47
    iget-object v2, p0, LM/j;->p:LA/f;

    .line 48
    .line 49
    iget v3, p0, LM/j;->j:I

    .line 50
    .line 51
    invoke-virtual/range {v2 .. v8}, LA/f;->b(ILo/n;ILjava/lang/Object;J)V

    .line 52
    .line 53
    .line 54
    :cond_0
    iput-object v4, p0, LM/j;->z:Lo/n;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-void
.end method
