.class public final LM/m;
.super LM/f;
.source "SourceFile"


# instance fields
.field public final s:LM/g;

.field public t:LC/d;

.field public u:J

.field public volatile v:Z


# direct methods
.method public constructor <init>(Lt/h;Lt/k;Lo/n;ILjava/lang/Object;LM/g;)V
    .locals 11

    .line 1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v4, p3

    .line 16
    move v5, p4

    .line 17
    move-object/from16 v6, p5

    .line 18
    .line 19
    invoke-direct/range {v0 .. v10}, LM/f;-><init>(Lt/h;Lt/k;ILo/n;ILjava/lang/Object;JJ)V

    .line 20
    .line 21
    .line 22
    move-object/from16 p1, p6

    .line 23
    .line 24
    iput-object p1, p0, LM/m;->s:LM/g;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 7

    .line 1
    iget-wide v0, p0, LM/m;->u:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LM/m;->s:LM/g;

    .line 10
    .line 11
    iget-object v2, p0, LM/m;->t:LC/d;

    .line 12
    .line 13
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    move-object v1, v0

    .line 19
    check-cast v1, LM/e;

    .line 20
    .line 21
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    invoke-virtual/range {v1 .. v6}, LM/e;->a(LC/d;JJ)V

    .line 27
    .line 28
    .line 29
    :cond_0
    :try_start_0
    iget-object v0, p0, LM/f;->k:Lt/k;

    .line 30
    .line 31
    iget-wide v1, p0, LM/m;->u:J

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Lt/k;->a(J)Lt/k;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, LT/l;

    .line 38
    .line 39
    iget-object v2, p0, LM/f;->r:Lt/y;

    .line 40
    .line 41
    iget-wide v3, v0, Lt/k;->e:J

    .line 42
    .line 43
    invoke-virtual {v2, v0}, Lt/y;->c(Lt/k;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    invoke-direct/range {v1 .. v6}, LT/l;-><init>(Lo/g;JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 48
    .line 49
    .line 50
    :goto_0
    :try_start_1
    iget-boolean v0, p0, LM/m;->v:Z

    .line 51
    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    iget-object v0, p0, LM/m;->s:LM/g;

    .line 55
    .line 56
    check-cast v0, LM/e;

    .line 57
    .line 58
    iget-object v0, v0, LM/e;->j:LT/o;

    .line 59
    .line 60
    sget-object v2, LM/e;->t:LT/s;

    .line 61
    .line 62
    invoke-interface {v0, v1, v2}, LT/o;->i(LT/p;LT/s;)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    const/4 v2, 0x0

    .line 67
    const/4 v3, 0x1

    .line 68
    if-eq v0, v3, :cond_1

    .line 69
    .line 70
    move v4, v3

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move v4, v2

    .line 73
    :goto_1
    invoke-static {v4}, Lr/k;->g(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    .line 76
    if-nez v0, :cond_2

    .line 77
    .line 78
    move v2, v3

    .line 79
    :cond_2
    if-eqz v2, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :try_start_2
    iget-wide v0, v1, LT/l;->m:J

    .line 85
    .line 86
    iget-object v2, p0, LM/f;->k:Lt/k;

    .line 87
    .line 88
    iget-wide v2, v2, Lt/k;->e:J

    .line 89
    .line 90
    sub-long/2addr v0, v2

    .line 91
    iput-wide v0, p0, LM/m;->u:J

    .line 92
    .line 93
    iget-object v0, p0, LM/m;->s:LM/g;

    .line 94
    .line 95
    check-cast v0, LM/e;

    .line 96
    .line 97
    iget-object v0, v0, LM/e;->q:LT/C;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 98
    .line 99
    iget-object v0, p0, LM/f;->r:Lt/y;

    .line 100
    .line 101
    invoke-static {v0}, Le1/d;->i(Lt/h;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    goto :goto_3

    .line 107
    :goto_2
    :try_start_3
    iget-wide v1, v1, LT/l;->m:J

    .line 108
    .line 109
    iget-object v3, p0, LM/f;->k:Lt/k;

    .line 110
    .line 111
    iget-wide v3, v3, Lt/k;->e:J

    .line 112
    .line 113
    sub-long/2addr v1, v3

    .line 114
    iput-wide v1, p0, LM/m;->u:J

    .line 115
    .line 116
    iget-object v1, p0, LM/m;->s:LM/g;

    .line 117
    .line 118
    check-cast v1, LM/e;

    .line 119
    .line 120
    iget-object v1, v1, LM/e;->q:LT/C;

    .line 121
    .line 122
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 123
    :goto_3
    iget-object v1, p0, LM/f;->r:Lt/y;

    .line 124
    .line 125
    invoke-static {v1}, Le1/d;->i(Lt/h;)V

    .line 126
    .line 127
    .line 128
    throw v0
.end method

.method public final w()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM/m;->v:Z

    .line 3
    .line 4
    return-void
.end method
