.class public final LR/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:LR/q;

.field public c:Lo/n;

.field public d:J

.field public e:J

.field public f:J

.field public g:J

.field public h:J

.field public i:Z

.field public j:Z

.field public k:J

.field public l:LR/z;

.field public m:Ljava/util/concurrent/Executor;

.field public final synthetic n:LR/p;


# direct methods
.method public constructor <init>(LR/p;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR/l;->n:LR/p;

    .line 5
    .line 6
    invoke-static {p2}, Lr/w;->G(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LR/l;->a:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance p1, LR/q;

    .line 17
    .line 18
    invoke-direct {p1}, LR/q;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LR/l;->b:LR/q;

    .line 22
    .line 23
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    iput-wide p1, p0, LR/l;->h:J

    .line 29
    .line 30
    sget-object p1, LR/z;->f:LB/k;

    .line 31
    .line 32
    iput-object p1, p0, LR/l;->l:LR/z;

    .line 33
    .line 34
    sget-object p1, LR/p;->o:LC0/d;

    .line 35
    .line 36
    iput-object p1, p0, LR/l;->m:Ljava/util/concurrent/Executor;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LR/l;->i:Z

    .line 3
    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, LR/l;->h:J

    .line 10
    .line 11
    iget-object v2, p0, LR/l;->n:LR/p;

    .line 12
    .line 13
    iget v3, v2, LR/p;->n:I

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-ne v3, v4, :cond_8

    .line 17
    .line 18
    iget v3, v2, LR/p;->m:I

    .line 19
    .line 20
    add-int/2addr v3, v4

    .line 21
    iput v3, v2, LR/p;->m:I

    .line 22
    .line 23
    iget-object v3, v2, LR/p;->f:LC/d;

    .line 24
    .line 25
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    const-wide/16 v6, 0x0

    .line 31
    .line 32
    const/4 v8, 0x1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iget-object p1, v3, LC/d;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, LR/r;

    .line 38
    .line 39
    iget-object v9, p1, LR/r;->b:LR/u;

    .line 40
    .line 41
    iput-wide v6, v9, LR/u;->m:J

    .line 42
    .line 43
    const-wide/16 v10, -0x1

    .line 44
    .line 45
    iput-wide v10, v9, LR/u;->p:J

    .line 46
    .line 47
    iput-wide v10, v9, LR/u;->n:J

    .line 48
    .line 49
    iput-wide v4, p1, LR/r;->g:J

    .line 50
    .line 51
    iput-wide v4, p1, LR/r;->e:J

    .line 52
    .line 53
    invoke-virtual {p1, v8}, LR/r;->d(I)V

    .line 54
    .line 55
    .line 56
    iput-wide v4, p1, LR/r;->h:J

    .line 57
    .line 58
    :cond_0
    iget-object p1, v3, LC/d;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p1, LR/v;

    .line 61
    .line 62
    iget-object v3, p1, LR/v;->d:Ln0/d;

    .line 63
    .line 64
    iget-object v9, p1, LR/v;->f:Le/f;

    .line 65
    .line 66
    const/4 v10, 0x0

    .line 67
    iput v10, v9, Le/f;->a:I

    .line 68
    .line 69
    iput v10, v9, Le/f;->b:I

    .line 70
    .line 71
    iput-wide v4, p1, LR/v;->j:J

    .line 72
    .line 73
    iget-object v4, p1, LR/v;->e:Ln0/d;

    .line 74
    .line 75
    invoke-virtual {v4}, Ln0/d;->g()I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-lez v5, :cond_3

    .line 80
    .line 81
    invoke-virtual {v4}, Ln0/d;->g()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-lez v5, :cond_1

    .line 86
    .line 87
    move v5, v8

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    move v5, v10

    .line 90
    :goto_0
    invoke-static {v5}, Lr/k;->c(Z)V

    .line 91
    .line 92
    .line 93
    :goto_1
    invoke-virtual {v4}, Ln0/d;->g()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-le v5, v8, :cond_2

    .line 98
    .line 99
    invoke-virtual {v4}, Ln0/d;->d()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    invoke-virtual {v4}, Ln0/d;->d()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    check-cast v5, Ljava/lang/Long;

    .line 111
    .line 112
    invoke-virtual {v4, v6, v7, v5}, Ln0/d;->a(JLjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_3
    iget-object v4, p1, LR/v;->g:Lo/Y;

    .line 116
    .line 117
    if-nez v4, :cond_6

    .line 118
    .line 119
    invoke-virtual {v3}, Ln0/d;->g()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-lez v4, :cond_7

    .line 124
    .line 125
    invoke-virtual {v3}, Ln0/d;->g()I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-lez v4, :cond_4

    .line 130
    .line 131
    move v10, v8

    .line 132
    :cond_4
    invoke-static {v10}, Lr/k;->c(Z)V

    .line 133
    .line 134
    .line 135
    :goto_2
    invoke-virtual {v3}, Ln0/d;->g()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-le v4, v8, :cond_5

    .line 140
    .line 141
    invoke-virtual {v3}, Ln0/d;->d()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_5
    invoke-virtual {v3}, Ln0/d;->d()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    check-cast v3, Lo/Y;

    .line 153
    .line 154
    iput-object v3, p1, LR/v;->g:Lo/Y;

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_6
    invoke-virtual {v3}, Ln0/d;->b()V

    .line 158
    .line 159
    .line 160
    :cond_7
    :goto_3
    iget-object p1, v2, LR/p;->k:Lr/s;

    .line 161
    .line 162
    invoke-static {p1}, Lr/k;->h(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    new-instance v3, LB/r;

    .line 166
    .line 167
    const/4 v4, 0x4

    .line 168
    invoke-direct {v3, v2, v4}, LB/r;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v3}, Lr/s;->c(Ljava/lang/Runnable;)Z

    .line 172
    .line 173
    .line 174
    :cond_8
    iput-wide v0, p0, LR/l;->k:J

    .line 175
    .line 176
    return-void
.end method

.method public final b(JZJJLH/p;)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p8

    .line 4
    .line 5
    iget-object v2, v1, LR/l;->n:LR/p;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 9
    .line 10
    .line 11
    iget-wide v4, v1, LR/l;->f:J

    .line 12
    .line 13
    sub-long v7, p1, v4

    .line 14
    .line 15
    :try_start_0
    iget-object v6, v2, LR/p;->b:LR/r;

    .line 16
    .line 17
    iget-wide v13, v1, LR/l;->d:J

    .line 18
    .line 19
    iget-object v4, v1, LR/l;->b:LR/q;

    .line 20
    .line 21
    move/from16 v15, p3

    .line 22
    .line 23
    move-wide/from16 v9, p4

    .line 24
    .line 25
    move-wide/from16 v11, p6

    .line 26
    .line 27
    move-object/from16 v16, v4

    .line 28
    .line 29
    invoke-virtual/range {v6 .. v16}, LR/r;->a(JJJJZLR/q;)I

    .line 30
    .line 31
    .line 32
    move-result v4
    :try_end_0
    .catch Lv/m; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    const/4 v5, 0x4

    .line 34
    if-ne v4, v5, :cond_0

    .line 35
    .line 36
    return v3

    .line 37
    :cond_0
    iget-wide v4, v1, LR/l;->g:J

    .line 38
    .line 39
    cmp-long v4, v7, v4

    .line 40
    .line 41
    if-gez v4, :cond_1

    .line 42
    .line 43
    if-nez p3, :cond_1

    .line 44
    .line 45
    iget-object v2, v0, LH/p;->l:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, LR/g;

    .line 48
    .line 49
    iget-object v3, v0, LH/p;->k:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, LE/n;

    .line 52
    .line 53
    iget v0, v0, LH/p;->j:I

    .line 54
    .line 55
    invoke-virtual {v2, v3, v0}, LR/g;->G0(LE/n;I)V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    return v0

    .line 60
    :cond_1
    move-wide/from16 v9, p4

    .line 61
    .line 62
    move-wide/from16 v11, p6

    .line 63
    .line 64
    invoke-virtual {v1, v9, v10, v11, v12}, LR/l;->f(JJ)V

    .line 65
    .line 66
    .line 67
    iget-boolean v0, v1, LR/l;->j:Z

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    iget-wide v4, v1, LR/l;->k:J

    .line 72
    .line 73
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    cmp-long v0, v4, v6

    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    iget v0, v2, LR/p;->m:I

    .line 83
    .line 84
    if-nez v0, :cond_2

    .line 85
    .line 86
    iget-object v0, v2, LR/p;->c:LR/v;

    .line 87
    .line 88
    iget-wide v8, v0, LR/v;->j:J

    .line 89
    .line 90
    cmp-long v0, v8, v6

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    cmp-long v0, v8, v4

    .line 95
    .line 96
    if-gez v0, :cond_3

    .line 97
    .line 98
    :cond_2
    return v3

    .line 99
    :cond_3
    invoke-virtual {v1}, LR/l;->e()V

    .line 100
    .line 101
    .line 102
    iput-boolean v3, v1, LR/l;->j:Z

    .line 103
    .line 104
    iput-wide v6, v1, LR/l;->k:J

    .line 105
    .line 106
    :cond_4
    const/4 v0, 0x0

    .line 107
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :catch_0
    move-exception v0

    .line 112
    new-instance v2, LR/A;

    .line 113
    .line 114
    iget-object v3, v1, LR/l;->c:Lo/n;

    .line 115
    .line 116
    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-direct {v2, v0, v3}, LR/A;-><init>(Ljava/lang/Exception;Lo/n;)V

    .line 120
    .line 121
    .line 122
    throw v2
.end method

.method public final c(Lo/n;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR/l;->n:LR/p;

    .line 2
    .line 3
    iget v1, v0, LR/p;->n:I

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p1, Lo/n;->B:Lo/f;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lo/f;->d()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_2

    .line 22
    .line 23
    :cond_1
    sget-object v1, Lo/f;->h:Lo/f;

    .line 24
    .line 25
    :cond_2
    iget v1, v1, Lo/f;->c:I

    .line 26
    .line 27
    const/4 v2, 0x7

    .line 28
    if-ne v1, v2, :cond_3

    .line 29
    .line 30
    sget v1, Lr/w;->a:I

    .line 31
    .line 32
    const/16 v2, 0x22

    .line 33
    .line 34
    if-ge v1, v2, :cond_3

    .line 35
    .line 36
    new-instance v1, Lo/f;

    .line 37
    .line 38
    :cond_3
    iget-object v1, v0, LR/p;->g:Lr/q;

    .line 39
    .line 40
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-virtual {v1, v2, v3}, Lr/q;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Lr/s;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, v0, LR/p;->k:Lr/s;

    .line 53
    .line 54
    :try_start_0
    iget-object v1, v0, LR/p;->d:LR/o;

    .line 55
    .line 56
    sget-object v2, LS0/Z;->n:LS0/Z;

    .line 57
    .line 58
    invoke-virtual {v1}, LR/o;->a()V

    .line 59
    .line 60
    .line 61
    iget-object v0, v0, LR/p;->l:Landroid/util/Pair;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v1, Landroid/view/Surface;

    .line 68
    .line 69
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Lr/p;

    .line 72
    .line 73
    iget p1, v0, Lr/p;->a:I
    :try_end_0
    .catch Lo/W; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catch_0
    move-exception v0

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    :goto_1
    throw v3

    .line 79
    :goto_2
    new-instance v1, LR/A;

    .line 80
    .line 81
    invoke-direct {v1, v0, p1}, LR/A;-><init>(Ljava/lang/Exception;Lo/n;)V

    .line 82
    .line 83
    .line 84
    throw v1
.end method

.method public final d(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LR/l;->n:LR/p;

    .line 2
    .line 3
    iget-object v0, v0, LR/p;->f:LC/d;

    .line 4
    .line 5
    iget-object v0, v0, LC/d;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LR/r;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, LR/r;->c(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e()V
    .locals 8

    .line 1
    iget-object v0, p0, LR/l;->c:Lo/n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v1, p0, LR/l;->a:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LR/l;->c:Lo/n;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v1}, Lr/k;->h(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, v0, Lo/n;->B:Lo/f;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v2}, Lo/f;->d()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    :cond_1
    sget-object v2, Lo/f;->h:Lo/f;

    .line 33
    .line 34
    :cond_2
    iget v2, v0, Lo/n;->u:I

    .line 35
    .line 36
    iget v0, v0, Lo/n;->v:I

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x1

    .line 40
    if-lez v2, :cond_3

    .line 41
    .line 42
    move v5, v4

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    move v5, v3

    .line 45
    :goto_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v7, "width must be positive, but is: "

    .line 48
    .line 49
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2, v5}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 60
    .line 61
    .line 62
    if-lez v0, :cond_4

    .line 63
    .line 64
    move v3, v4

    .line 65
    :cond_4
    new-instance v2, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v4, "height must be positive, but is: "

    .line 68
    .line 69
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {v0, v3}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 80
    .line 81
    .line 82
    throw v1
.end method

.method public final f(JJ)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LR/l;->n:LR/p;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, LR/p;->a(LR/p;JJ)V
    :try_end_0
    .catch Lv/m; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, LR/A;

    .line 9
    .line 10
    iget-object p3, p0, LR/l;->c:Lo/n;

    .line 11
    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p3, Lo/m;

    .line 16
    .line 17
    invoke-direct {p3}, Lo/m;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance p4, Lo/n;

    .line 21
    .line 22
    invoke-direct {p4, p3}, Lo/n;-><init>(Lo/m;)V

    .line 23
    .line 24
    .line 25
    move-object p3, p4

    .line 26
    :goto_0
    invoke-direct {p2, p1, p3}, LR/A;-><init>(Ljava/lang/Exception;Lo/n;)V

    .line 27
    .line 28
    .line 29
    throw p2
.end method

.method public final g(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LR/l;->n:LR/p;

    .line 2
    .line 3
    iget-object v0, v0, LR/p;->f:LC/d;

    .line 4
    .line 5
    iget-object v0, v0, LC/d;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LR/r;

    .line 8
    .line 9
    iget-object v0, v0, LR/r;->b:LR/u;

    .line 10
    .line 11
    iget v1, v0, LR/u;->j:I

    .line 12
    .line 13
    if-ne v1, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iput p1, v0, LR/u;->j:I

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-virtual {v0, p1}, LR/u;->d(Z)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public final h(Landroid/view/Surface;Lr/p;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR/l;->n:LR/p;

    .line 2
    .line 3
    iget-object v1, v0, LR/p;->l:Landroid/util/Pair;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Landroid/view/Surface;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, v0, LR/p;->l:Landroid/util/Pair;

    .line 18
    .line 19
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lr/p;

    .line 22
    .line 23
    invoke-virtual {v1, p2}, Lr/p;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, v0, LR/p;->l:Landroid/util/Pair;

    .line 35
    .line 36
    iget p1, p2, Lr/p;->a:I

    .line 37
    .line 38
    return-void
.end method

.method public final i(F)V
    .locals 1

    .line 1
    iget-object v0, p0, LR/l;->n:LR/p;

    .line 2
    .line 3
    iget-object v0, v0, LR/p;->f:LC/d;

    .line 4
    .line 5
    iget-object v0, v0, LC/d;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LR/r;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, LR/r;->h(F)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final j(JJJJ)V
    .locals 2

    .line 1
    iget-wide v0, p0, LR/l;->e:J

    .line 2
    .line 3
    cmp-long v0, v0, p3

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, LR/l;->f:J

    .line 8
    .line 9
    cmp-long v0, v0, p5

    .line 10
    .line 11
    :cond_0
    iput-wide p1, p0, LR/l;->d:J

    .line 12
    .line 13
    iput-wide p3, p0, LR/l;->e:J

    .line 14
    .line 15
    iput-wide p5, p0, LR/l;->f:J

    .line 16
    .line 17
    iput-wide p7, p0, LR/l;->g:J

    .line 18
    .line 19
    return-void
.end method

.method public final k(Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR/l;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LR/l;->n:LR/p;

    .line 17
    .line 18
    iget-object p1, p1, LR/p;->e:LS0/Z;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LR/l;->e()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
