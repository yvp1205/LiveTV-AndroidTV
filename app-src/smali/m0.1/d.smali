.class public final Lm0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;


# instance fields
.field public final a:J

.field public final b:Lr/o;

.field public final c:LT/A;

.field public final d:LT/w;

.field public final e:LT/y;

.field public final f:LT/n;

.field public g:LT/q;

.field public h:LT/I;

.field public i:LT/I;

.field public j:I

.field public k:Lo/B;

.field public l:J

.field public m:J

.field public n:J

.field public o:J

.field public p:I

.field public q:Lm0/f;

.field public r:Z

.field public s:Z

.field public t:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 1
    invoke-direct {p0, v0, v1}, Lm0/d;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lm0/d;->a:J

    .line 4
    new-instance p1, Lr/o;

    const/16 p2, 0xa

    invoke-direct {p1, p2}, Lr/o;-><init>(I)V

    iput-object p1, p0, Lm0/d;->b:Lr/o;

    .line 5
    new-instance p1, LT/A;

    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lm0/d;->c:LT/A;

    .line 8
    new-instance p1, LT/w;

    invoke-direct {p1}, LT/w;-><init>()V

    iput-object p1, p0, Lm0/d;->d:LT/w;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide p1, p0, Lm0/d;->l:J

    .line 10
    new-instance p1, LT/y;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LT/y;-><init>(I)V

    iput-object p1, p0, Lm0/d;->e:LT/y;

    .line 11
    new-instance p1, LT/n;

    invoke-direct {p1}, LT/n;-><init>()V

    iput-object p1, p0, Lm0/d;->f:LT/n;

    .line 12
    iput-object p1, p0, Lm0/d;->i:LT/I;

    const-wide/16 p1, -0x1

    .line 13
    iput-wide p1, p0, Lm0/d;->o:J

    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lm0/d;->j:I

    .line 3
    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, Lm0/d;->l:J

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lm0/d;->m:J

    .line 14
    .line 15
    iput p1, p0, Lm0/d;->p:I

    .line 16
    .line 17
    iput-wide p3, p0, Lm0/d;->t:J

    .line 18
    .line 19
    iget-object p1, p0, Lm0/d;->q:Lm0/f;

    .line 20
    .line 21
    instance-of p2, p1, Lm0/b;

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    check-cast p1, Lm0/b;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    throw p1
.end method

.method public final b()V
    .locals 9

    .line 1
    iget-object v0, p0, Lm0/d;->q:Lm0/f;

    .line 2
    .line 3
    instance-of v1, v0, Lm0/a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lm0/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lm0/a;->f()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-wide v0, p0, Lm0/d;->o:J

    .line 16
    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    cmp-long v2, v0, v2

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, p0, Lm0/d;->q:Lm0/f;

    .line 24
    .line 25
    invoke-interface {v2}, Lm0/f;->d()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    cmp-long v0, v0, v2

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lm0/d;->q:Lm0/f;

    .line 34
    .line 35
    check-cast v0, Lm0/a;

    .line 36
    .line 37
    iget-wide v2, p0, Lm0/d;->o:J

    .line 38
    .line 39
    new-instance v1, Lm0/a;

    .line 40
    .line 41
    iget-wide v4, v0, Lm0/a;->h:J

    .line 42
    .line 43
    iget v6, v0, Lm0/a;->i:I

    .line 44
    .line 45
    iget v7, v0, Lm0/a;->j:I

    .line 46
    .line 47
    iget-boolean v8, v0, Lm0/a;->k:Z

    .line 48
    .line 49
    invoke-direct/range {v1 .. v8}, Lm0/a;-><init>(JJIIZ)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lm0/d;->q:Lm0/f;

    .line 53
    .line 54
    iget-object v0, p0, Lm0/d;->g:LT/q;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lm0/d;->q:Lm0/f;

    .line 60
    .line 61
    invoke-interface {v0, v1}, LT/q;->s(LT/C;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void
.end method

.method public final c(LT/q;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lm0/d;->g:LT/q;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, LT/q;->E(II)LT/I;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lm0/d;->h:LT/I;

    .line 10
    .line 11
    iput-object p1, p0, Lm0/d;->i:LT/I;

    .line 12
    .line 13
    iget-object p1, p0, Lm0/d;->g:LT/q;

    .line 14
    .line 15
    invoke-interface {p1}, LT/q;->k()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final d(LT/p;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lm0/d;->q:Lm0/f;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Lm0/f;->d()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    const-wide/16 v4, -0x1

    .line 11
    .line 12
    cmp-long v0, v2, v4

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, LT/p;->z()J

    .line 17
    .line 18
    .line 19
    move-result-wide v4

    .line 20
    const-wide/16 v6, 0x4

    .line 21
    .line 22
    sub-long/2addr v2, v6

    .line 23
    cmp-long v0, v4, v2

    .line 24
    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_0
    iget-object v0, p0, Lm0/d;->b:Lr/o;

    .line 29
    .line 30
    iget-object v0, v0, Lr/o;->a:[B

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x4

    .line 34
    invoke-interface {p1, v0, v2, v3, v1}, LT/p;->x([BIIZ)Z

    .line 35
    .line 36
    .line 37
    move-result p1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    xor-int/2addr p1, v1

    .line 39
    return p1

    .line 40
    :catch_0
    :goto_0
    return v1
.end method

.method public final f(LT/p;Z)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const v2, 0x8000

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/high16 v2, 0x20000

    .line 12
    .line 13
    :goto_0
    invoke-interface {v1}, LT/p;->o()V

    .line 14
    .line 15
    .line 16
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    const-wide/16 v5, 0x0

    .line 21
    .line 22
    cmp-long v3, v3, v5

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    if-nez v3, :cond_5

    .line 26
    .line 27
    iget-object v3, v0, Lm0/d;->e:LT/y;

    .line 28
    .line 29
    iget-object v3, v3, LT/y;->j:Lr/o;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    move v7, v4

    .line 33
    move-object v6, v5

    .line 34
    :goto_1
    :try_start_0
    iget-object v8, v3, Lr/o;->a:[B

    .line 35
    .line 36
    const/16 v9, 0xa

    .line 37
    .line 38
    invoke-interface {v1, v8, v4, v9}, LT/p;->B([BII)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v4}, Lr/o;->G(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Lr/o;->x()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    const v10, 0x494433

    .line 49
    .line 50
    .line 51
    if-eq v8, v10, :cond_1

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_1
    const/4 v8, 0x3

    .line 55
    invoke-virtual {v3, v8}, Lr/o;->H(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Lr/o;->t()I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    add-int/lit8 v10, v8, 0xa

    .line 63
    .line 64
    if-nez v6, :cond_2

    .line 65
    .line 66
    new-array v6, v10, [B

    .line 67
    .line 68
    iget-object v11, v3, Lr/o;->a:[B

    .line 69
    .line 70
    invoke-static {v11, v4, v6, v4, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1, v6, v9, v8}, LT/p;->B([BII)V

    .line 74
    .line 75
    .line 76
    new-instance v8, Lh0/h;

    .line 77
    .line 78
    invoke-direct {v8, v5}, Lh0/h;-><init>(LA0/a;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v8, v6, v10}, Lh0/h;->Y([BI)Lo/B;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    invoke-interface {v1, v8}, LT/p;->C(I)V

    .line 87
    .line 88
    .line 89
    :goto_2
    add-int/2addr v7, v10

    .line 90
    goto :goto_1

    .line 91
    :catch_0
    :goto_3
    invoke-interface {v1}, LT/p;->o()V

    .line 92
    .line 93
    .line 94
    invoke-interface {v1, v7}, LT/p;->C(I)V

    .line 95
    .line 96
    .line 97
    iput-object v6, v0, Lm0/d;->k:Lo/B;

    .line 98
    .line 99
    if-eqz v6, :cond_3

    .line 100
    .line 101
    iget-object v3, v0, Lm0/d;->d:LT/w;

    .line 102
    .line 103
    invoke-virtual {v3, v6}, LT/w;->b(Lo/B;)V

    .line 104
    .line 105
    .line 106
    :cond_3
    invoke-interface {v1}, LT/p;->z()J

    .line 107
    .line 108
    .line 109
    move-result-wide v5

    .line 110
    long-to-int v3, v5

    .line 111
    if-nez p2, :cond_4

    .line 112
    .line 113
    invoke-interface {v1, v3}, LT/p;->q(I)V

    .line 114
    .line 115
    .line 116
    :cond_4
    move v5, v4

    .line 117
    :goto_4
    move v6, v5

    .line 118
    move v7, v6

    .line 119
    goto :goto_5

    .line 120
    :cond_5
    move v3, v4

    .line 121
    move v5, v3

    .line 122
    goto :goto_4

    .line 123
    :goto_5
    invoke-virtual/range {p0 .. p1}, Lm0/d;->d(LT/p;)Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    const/4 v9, 0x1

    .line 128
    if-eqz v8, :cond_7

    .line 129
    .line 130
    if-lez v6, :cond_6

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_6
    invoke-virtual {v0}, Lm0/d;->b()V

    .line 134
    .line 135
    .line 136
    new-instance v1, Ljava/io/EOFException;

    .line 137
    .line 138
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 139
    .line 140
    .line 141
    throw v1

    .line 142
    :cond_7
    iget-object v8, v0, Lm0/d;->b:Lr/o;

    .line 143
    .line 144
    invoke-virtual {v8, v4}, Lr/o;->G(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v8}, Lr/o;->h()I

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v5, :cond_8

    .line 152
    .line 153
    int-to-long v10, v5

    .line 154
    const v12, -0x1f400

    .line 155
    .line 156
    .line 157
    and-int/2addr v12, v8

    .line 158
    int-to-long v12, v12

    .line 159
    const-wide/32 v14, -0x1f400

    .line 160
    .line 161
    .line 162
    and-long/2addr v10, v14

    .line 163
    cmp-long v10, v12, v10

    .line 164
    .line 165
    if-nez v10, :cond_9

    .line 166
    .line 167
    :cond_8
    invoke-static {v8}, LT/b;->j(I)I

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    const/4 v11, -0x1

    .line 172
    if-ne v10, v11, :cond_d

    .line 173
    .line 174
    :cond_9
    add-int/lit8 v5, v7, 0x1

    .line 175
    .line 176
    if-ne v7, v2, :cond_b

    .line 177
    .line 178
    if-eqz p2, :cond_a

    .line 179
    .line 180
    return v4

    .line 181
    :cond_a
    invoke-virtual {v0}, Lm0/d;->b()V

    .line 182
    .line 183
    .line 184
    new-instance v1, Ljava/io/EOFException;

    .line 185
    .line 186
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 187
    .line 188
    .line 189
    throw v1

    .line 190
    :cond_b
    if-eqz p2, :cond_c

    .line 191
    .line 192
    invoke-interface {v1}, LT/p;->o()V

    .line 193
    .line 194
    .line 195
    add-int v6, v3, v5

    .line 196
    .line 197
    invoke-interface {v1, v6}, LT/p;->C(I)V

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_c
    invoke-interface {v1, v9}, LT/p;->q(I)V

    .line 202
    .line 203
    .line 204
    :goto_6
    move v6, v4

    .line 205
    move v7, v5

    .line 206
    move v5, v6

    .line 207
    goto :goto_5

    .line 208
    :cond_d
    add-int/lit8 v6, v6, 0x1

    .line 209
    .line 210
    if-ne v6, v9, :cond_e

    .line 211
    .line 212
    iget-object v5, v0, Lm0/d;->c:LT/A;

    .line 213
    .line 214
    invoke-virtual {v5, v8}, LT/A;->a(I)Z

    .line 215
    .line 216
    .line 217
    move v5, v8

    .line 218
    goto :goto_9

    .line 219
    :cond_e
    const/4 v8, 0x4

    .line 220
    if-ne v6, v8, :cond_10

    .line 221
    .line 222
    :goto_7
    if-eqz p2, :cond_f

    .line 223
    .line 224
    add-int/2addr v3, v7

    .line 225
    invoke-interface {v1, v3}, LT/p;->q(I)V

    .line 226
    .line 227
    .line 228
    goto :goto_8

    .line 229
    :cond_f
    invoke-interface {v1}, LT/p;->o()V

    .line 230
    .line 231
    .line 232
    :goto_8
    iput v5, v0, Lm0/d;->j:I

    .line 233
    .line 234
    return v9

    .line 235
    :cond_10
    :goto_9
    add-int/lit8 v10, v10, -0x4

    .line 236
    .line 237
    invoke-interface {v1, v10}, LT/p;->C(I)V

    .line 238
    .line 239
    .line 240
    goto :goto_5
.end method

.method public final g(LT/p;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lm0/d;->f(LT/p;Z)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public final i(LT/p;LT/s;)I
    .locals 54

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lm0/d;->h:LT/I;

    .line 6
    .line 7
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget v2, Lr/w;->a:I

    .line 11
    .line 12
    iget v2, v0, Lm0/d;->j:I

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    iget-object v8, v0, Lm0/d;->c:LT/A;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v0, v1, v7}, Lm0/d;->f(LT/p;Z)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    const/16 p2, 0x0

    .line 24
    .line 25
    const/4 v7, -0x1

    .line 26
    const/4 v12, -0x1

    .line 27
    const-wide/32 v16, 0xf4240

    .line 28
    .line 29
    .line 30
    goto/16 :goto_29

    .line 31
    .line 32
    :cond_0
    :goto_0
    iget-object v2, v0, Lm0/d;->q:Lm0/f;

    .line 33
    .line 34
    iget-object v9, v0, Lm0/d;->b:Lr/o;

    .line 35
    .line 36
    const/4 v10, 0x1

    .line 37
    if-nez v2, :cond_31

    .line 38
    .line 39
    new-instance v2, Lr/o;

    .line 40
    .line 41
    iget v15, v8, LT/A;->b:I

    .line 42
    .line 43
    invoke-direct {v2, v15}, Lr/o;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iget-object v15, v2, Lr/o;->a:[B

    .line 47
    .line 48
    const-wide/32 v16, 0xf4240

    .line 49
    .line 50
    .line 51
    iget v3, v8, LT/A;->b:I

    .line 52
    .line 53
    invoke-interface {v1, v15, v7, v3}, LT/p;->B([BII)V

    .line 54
    .line 55
    .line 56
    iget v3, v8, LT/A;->a:I

    .line 57
    .line 58
    and-int/2addr v3, v10

    .line 59
    const/16 v4, 0x24

    .line 60
    .line 61
    const/16 v15, 0x15

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    iget v3, v8, LT/A;->e:I

    .line 66
    .line 67
    if-eq v3, v10, :cond_1

    .line 68
    .line 69
    move v3, v4

    .line 70
    :goto_1
    const/16 p2, 0x0

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_1
    :goto_2
    move v3, v15

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    iget v3, v8, LT/A;->e:I

    .line 76
    .line 77
    if-eq v3, v10, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const/16 v3, 0xd

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :goto_3
    iget v5, v2, Lr/o;->c:I

    .line 84
    .line 85
    const-wide/16 v18, 0x0

    .line 86
    .line 87
    add-int/lit8 v13, v3, 0x4

    .line 88
    .line 89
    const v14, 0x496e666f

    .line 90
    .line 91
    .line 92
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    const v11, 0x56425249

    .line 98
    .line 99
    .line 100
    const v12, 0x58696e67

    .line 101
    .line 102
    .line 103
    if-lt v5, v13, :cond_4

    .line 104
    .line 105
    invoke-virtual {v2, v3}, Lr/o;->G(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Lr/o;->h()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eq v3, v12, :cond_6

    .line 113
    .line 114
    if-ne v3, v14, :cond_4

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_4
    iget v3, v2, Lr/o;->c:I

    .line 118
    .line 119
    const/16 v5, 0x28

    .line 120
    .line 121
    if-lt v3, v5, :cond_5

    .line 122
    .line 123
    invoke-virtual {v2, v4}, Lr/o;->G(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Lr/o;->h()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-ne v3, v11, :cond_5

    .line 131
    .line 132
    move v3, v11

    .line 133
    goto :goto_4

    .line 134
    :cond_5
    move v3, v7

    .line 135
    :cond_6
    :goto_4
    iget-object v4, v0, Lm0/d;->d:LT/w;

    .line 136
    .line 137
    const-wide/16 v22, -0x1

    .line 138
    .line 139
    if-eq v3, v14, :cond_11

    .line 140
    .line 141
    if-eq v3, v11, :cond_7

    .line 142
    .line 143
    if-eq v3, v12, :cond_11

    .line 144
    .line 145
    invoke-interface {v1}, LT/p;->o()V

    .line 146
    .line 147
    .line 148
    move-object/from16 v35, p2

    .line 149
    .line 150
    :goto_5
    move-object v15, v4

    .line 151
    goto/16 :goto_1b

    .line 152
    .line 153
    :cond_7
    invoke-interface {v1}, LT/p;->getLength()J

    .line 154
    .line 155
    .line 156
    move-result-wide v11

    .line 157
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 158
    .line 159
    .line 160
    move-result-wide v13

    .line 161
    const/4 v3, 0x6

    .line 162
    invoke-virtual {v2, v3}, Lr/o;->H(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2}, Lr/o;->h()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    iget v15, v8, LT/A;->b:I

    .line 170
    .line 171
    int-to-long v6, v15

    .line 172
    add-long/2addr v6, v13

    .line 173
    move-wide/from16 v26, v6

    .line 174
    .line 175
    int-to-long v5, v3

    .line 176
    add-long v6, v26, v5

    .line 177
    .line 178
    invoke-virtual {v2}, Lr/o;->h()I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-gtz v3, :cond_8

    .line 183
    .line 184
    :goto_6
    move-object/from16 v35, p2

    .line 185
    .line 186
    goto/16 :goto_b

    .line 187
    .line 188
    :cond_8
    iget v5, v8, LT/A;->c:I

    .line 189
    .line 190
    move-wide/from16 v33, v11

    .line 191
    .line 192
    int-to-long v10, v3

    .line 193
    const/16 v3, 0x7d00

    .line 194
    .line 195
    if-lt v5, v3, :cond_9

    .line 196
    .line 197
    const/16 v3, 0x480

    .line 198
    .line 199
    :goto_7
    move-wide/from16 v26, v10

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_9
    const/16 v3, 0x240

    .line 203
    .line 204
    goto :goto_7

    .line 205
    :goto_8
    int-to-long v10, v3

    .line 206
    mul-long v28, v10, v16

    .line 207
    .line 208
    int-to-long v10, v5

    .line 209
    sget-object v32, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 210
    .line 211
    move-wide/from16 v30, v10

    .line 212
    .line 213
    invoke-static/range {v26 .. v32}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    .line 214
    .line 215
    .line 216
    move-result-wide v38

    .line 217
    invoke-virtual {v2}, Lr/o;->A()I

    .line 218
    .line 219
    .line 220
    move-result v3

    .line 221
    invoke-virtual {v2}, Lr/o;->A()I

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    invoke-virtual {v2}, Lr/o;->A()I

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    const/4 v11, 0x2

    .line 230
    invoke-virtual {v2, v11}, Lr/o;->H(I)V

    .line 231
    .line 232
    .line 233
    iget v12, v8, LT/A;->b:I

    .line 234
    .line 235
    int-to-long v11, v12

    .line 236
    add-long/2addr v13, v11

    .line 237
    new-array v11, v3, [J

    .line 238
    .line 239
    new-array v12, v3, [J

    .line 240
    .line 241
    const/4 v15, 0x0

    .line 242
    :goto_9
    if-ge v15, v3, :cond_e

    .line 243
    .line 244
    move-object/from16 v36, v11

    .line 245
    .line 246
    move-object/from16 v37, v12

    .line 247
    .line 248
    int-to-long v11, v15

    .line 249
    mul-long v11, v11, v38

    .line 250
    .line 251
    move-wide/from16 v27, v11

    .line 252
    .line 253
    int-to-long v11, v3

    .line 254
    div-long v11, v27, v11

    .line 255
    .line 256
    aput-wide v11, v36, v15

    .line 257
    .line 258
    aput-wide v13, v37, v15

    .line 259
    .line 260
    const/4 v11, 0x1

    .line 261
    if-eq v10, v11, :cond_d

    .line 262
    .line 263
    const/4 v11, 0x2

    .line 264
    if-eq v10, v11, :cond_c

    .line 265
    .line 266
    const/4 v12, 0x3

    .line 267
    if-eq v10, v12, :cond_b

    .line 268
    .line 269
    const/4 v12, 0x4

    .line 270
    if-eq v10, v12, :cond_a

    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_a
    invoke-virtual {v2}, Lr/o;->y()I

    .line 274
    .line 275
    .line 276
    move-result v12

    .line 277
    goto :goto_a

    .line 278
    :cond_b
    invoke-virtual {v2}, Lr/o;->x()I

    .line 279
    .line 280
    .line 281
    move-result v12

    .line 282
    goto :goto_a

    .line 283
    :cond_c
    invoke-virtual {v2}, Lr/o;->A()I

    .line 284
    .line 285
    .line 286
    move-result v12

    .line 287
    goto :goto_a

    .line 288
    :cond_d
    const/4 v11, 0x2

    .line 289
    invoke-virtual {v2}, Lr/o;->u()I

    .line 290
    .line 291
    .line 292
    move-result v12

    .line 293
    :goto_a
    int-to-long v11, v12

    .line 294
    move/from16 v27, v10

    .line 295
    .line 296
    move-wide/from16 v28, v11

    .line 297
    .line 298
    int-to-long v10, v5

    .line 299
    mul-long v11, v28, v10

    .line 300
    .line 301
    add-long/2addr v13, v11

    .line 302
    add-int/lit8 v15, v15, 0x1

    .line 303
    .line 304
    move/from16 v10, v27

    .line 305
    .line 306
    move-object/from16 v11, v36

    .line 307
    .line 308
    move-object/from16 v12, v37

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :cond_e
    move-object/from16 v36, v11

    .line 312
    .line 313
    move-object/from16 v37, v12

    .line 314
    .line 315
    cmp-long v2, v33, v22

    .line 316
    .line 317
    const-string v3, ", "

    .line 318
    .line 319
    const-string v5, "VbriSeeker"

    .line 320
    .line 321
    if-eqz v2, :cond_f

    .line 322
    .line 323
    cmp-long v2, v33, v6

    .line 324
    .line 325
    if-eqz v2, :cond_f

    .line 326
    .line 327
    new-instance v2, Ljava/lang/StringBuilder;

    .line 328
    .line 329
    const-string v10, "VBRI data size mismatch: "

    .line 330
    .line 331
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    move-wide/from16 v10, v33

    .line 335
    .line 336
    invoke-virtual {v2, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-static {v5, v2}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    :cond_f
    cmp-long v2, v6, v13

    .line 353
    .line 354
    if-eqz v2, :cond_10

    .line 355
    .line 356
    new-instance v2, Ljava/lang/StringBuilder;

    .line 357
    .line 358
    const-string v10, "VBRI bytes and ToC mismatch (using max): "

    .line 359
    .line 360
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v2, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    const-string v3, "\nSeeking will be inaccurate."

    .line 373
    .line 374
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    invoke-static {v5, v2}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v6, v7, v13, v14}, Ljava/lang/Math;->max(JJ)J

    .line 385
    .line 386
    .line 387
    move-result-wide v6

    .line 388
    :cond_10
    move-wide/from16 v40, v6

    .line 389
    .line 390
    new-instance v35, Lm0/g;

    .line 391
    .line 392
    iget v2, v8, LT/A;->f:I

    .line 393
    .line 394
    move/from16 v42, v2

    .line 395
    .line 396
    invoke-direct/range {v35 .. v42}, Lm0/g;-><init>([J[JJJI)V

    .line 397
    .line 398
    .line 399
    :goto_b
    iget v2, v8, LT/A;->b:I

    .line 400
    .line 401
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 402
    .line 403
    .line 404
    goto/16 :goto_5

    .line 405
    .line 406
    :cond_11
    invoke-virtual {v2}, Lr/o;->h()I

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    and-int/lit8 v6, v5, 0x1

    .line 411
    .line 412
    if-eqz v6, :cond_12

    .line 413
    .line 414
    invoke-virtual {v2}, Lr/o;->y()I

    .line 415
    .line 416
    .line 417
    move-result v6

    .line 418
    goto :goto_c

    .line 419
    :cond_12
    const/4 v6, -0x1

    .line 420
    :goto_c
    and-int/lit8 v7, v5, 0x2

    .line 421
    .line 422
    if-eqz v7, :cond_13

    .line 423
    .line 424
    invoke-virtual {v2}, Lr/o;->w()J

    .line 425
    .line 426
    .line 427
    move-result-wide v10

    .line 428
    move-wide/from16 v40, v10

    .line 429
    .line 430
    goto :goto_d

    .line 431
    :cond_13
    move-wide/from16 v40, v22

    .line 432
    .line 433
    :goto_d
    and-int/lit8 v7, v5, 0x4

    .line 434
    .line 435
    const/4 v10, 0x4

    .line 436
    if-ne v7, v10, :cond_15

    .line 437
    .line 438
    const/16 v7, 0x64

    .line 439
    .line 440
    new-array v10, v7, [J

    .line 441
    .line 442
    const/4 v11, 0x0

    .line 443
    :goto_e
    if-ge v11, v7, :cond_14

    .line 444
    .line 445
    invoke-virtual {v2}, Lr/o;->u()I

    .line 446
    .line 447
    .line 448
    move-result v13

    .line 449
    int-to-long v13, v13

    .line 450
    aput-wide v13, v10, v11

    .line 451
    .line 452
    add-int/lit8 v11, v11, 0x1

    .line 453
    .line 454
    goto :goto_e

    .line 455
    :cond_14
    move-object/from16 v42, v10

    .line 456
    .line 457
    goto :goto_f

    .line 458
    :cond_15
    move-object/from16 v42, p2

    .line 459
    .line 460
    :goto_f
    and-int/lit8 v5, v5, 0x8

    .line 461
    .line 462
    if-eqz v5, :cond_16

    .line 463
    .line 464
    const/4 v10, 0x4

    .line 465
    invoke-virtual {v2, v10}, Lr/o;->H(I)V

    .line 466
    .line 467
    .line 468
    :cond_16
    invoke-virtual {v2}, Lr/o;->a()I

    .line 469
    .line 470
    .line 471
    move-result v5

    .line 472
    const/16 v7, 0x18

    .line 473
    .line 474
    if-lt v5, v7, :cond_17

    .line 475
    .line 476
    invoke-virtual {v2, v15}, Lr/o;->H(I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v2}, Lr/o;->x()I

    .line 480
    .line 481
    .line 482
    move-result v2

    .line 483
    const v5, 0xfff000

    .line 484
    .line 485
    .line 486
    and-int/2addr v5, v2

    .line 487
    shr-int/lit8 v5, v5, 0xc

    .line 488
    .line 489
    and-int/lit16 v2, v2, 0xfff

    .line 490
    .line 491
    goto :goto_10

    .line 492
    :cond_17
    const/4 v2, -0x1

    .line 493
    const/4 v5, -0x1

    .line 494
    :goto_10
    int-to-long v6, v6

    .line 495
    iget v10, v8, LT/A;->b:I

    .line 496
    .line 497
    iget v11, v8, LT/A;->c:I

    .line 498
    .line 499
    iget v13, v8, LT/A;->f:I

    .line 500
    .line 501
    iget v14, v8, LT/A;->g:I

    .line 502
    .line 503
    iget v15, v4, LT/w;->a:I

    .line 504
    .line 505
    const/4 v12, -0x1

    .line 506
    if-eq v15, v12, :cond_18

    .line 507
    .line 508
    iget v15, v4, LT/w;->b:I

    .line 509
    .line 510
    if-eq v15, v12, :cond_18

    .line 511
    .line 512
    goto :goto_11

    .line 513
    :cond_18
    if-eq v5, v12, :cond_19

    .line 514
    .line 515
    if-eq v2, v12, :cond_19

    .line 516
    .line 517
    iput v5, v4, LT/w;->a:I

    .line 518
    .line 519
    iput v2, v4, LT/w;->b:I

    .line 520
    .line 521
    :cond_19
    :goto_11
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 522
    .line 523
    .line 524
    move-result-wide v44

    .line 525
    invoke-interface {v1}, LT/p;->getLength()J

    .line 526
    .line 527
    .line 528
    move-result-wide v27

    .line 529
    cmp-long v2, v27, v22

    .line 530
    .line 531
    if-eqz v2, :cond_1b

    .line 532
    .line 533
    cmp-long v2, v40, v22

    .line 534
    .line 535
    if-eqz v2, :cond_1b

    .line 536
    .line 537
    invoke-interface {v1}, LT/p;->getLength()J

    .line 538
    .line 539
    .line 540
    move-result-wide v27

    .line 541
    move/from16 v39, v13

    .line 542
    .line 543
    add-long v12, v44, v40

    .line 544
    .line 545
    cmp-long v2, v27, v12

    .line 546
    .line 547
    if-eqz v2, :cond_1a

    .line 548
    .line 549
    new-instance v2, Ljava/lang/StringBuilder;

    .line 550
    .line 551
    const-string v5, "Data size mismatch between stream ("

    .line 552
    .line 553
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    move-object v15, v4

    .line 557
    invoke-interface {v1}, LT/p;->getLength()J

    .line 558
    .line 559
    .line 560
    move-result-wide v4

    .line 561
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    const-string v4, ") and Xing frame ("

    .line 565
    .line 566
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 567
    .line 568
    .line 569
    invoke-virtual {v2, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    const-string v4, "), using Xing value."

    .line 573
    .line 574
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v2

    .line 581
    const-string v4, "Mp3Extractor"

    .line 582
    .line 583
    invoke-static {v4, v2}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    goto :goto_12

    .line 587
    :cond_1a
    move-object v15, v4

    .line 588
    goto :goto_12

    .line 589
    :cond_1b
    move-object v15, v4

    .line 590
    move/from16 v39, v13

    .line 591
    .line 592
    :goto_12
    iget v2, v8, LT/A;->b:I

    .line 593
    .line 594
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 595
    .line 596
    .line 597
    const-wide/16 v4, 0x1

    .line 598
    .line 599
    const v2, 0x58696e67

    .line 600
    .line 601
    .line 602
    if-ne v3, v2, :cond_22

    .line 603
    .line 604
    cmp-long v2, v6, v22

    .line 605
    .line 606
    if-eqz v2, :cond_1d

    .line 607
    .line 608
    cmp-long v2, v6, v18

    .line 609
    .line 610
    if-nez v2, :cond_1c

    .line 611
    .line 612
    goto :goto_13

    .line 613
    :cond_1c
    int-to-long v2, v14

    .line 614
    mul-long/2addr v6, v2

    .line 615
    sub-long/2addr v6, v4

    .line 616
    invoke-static {v6, v7, v11}, Lr/w;->P(JI)J

    .line 617
    .line 618
    .line 619
    move-result-wide v2

    .line 620
    move-wide/from16 v47, v2

    .line 621
    .line 622
    goto :goto_14

    .line 623
    :cond_1d
    :goto_13
    move-wide/from16 v47, v20

    .line 624
    .line 625
    :goto_14
    cmp-long v2, v47, v20

    .line 626
    .line 627
    if-nez v2, :cond_1f

    .line 628
    .line 629
    :cond_1e
    :goto_15
    move-object/from16 v35, p2

    .line 630
    .line 631
    goto/16 :goto_1b

    .line 632
    .line 633
    :cond_1f
    cmp-long v2, v40, v22

    .line 634
    .line 635
    if-eqz v2, :cond_20

    .line 636
    .line 637
    if-nez v42, :cond_21

    .line 638
    .line 639
    :cond_20
    move/from16 v46, v10

    .line 640
    .line 641
    goto :goto_16

    .line 642
    :cond_21
    new-instance v33, Lm0/h;

    .line 643
    .line 644
    move/from16 v36, v10

    .line 645
    .line 646
    move-wide/from16 v34, v44

    .line 647
    .line 648
    move-wide/from16 v37, v47

    .line 649
    .line 650
    invoke-direct/range {v33 .. v42}, Lm0/h;-><init>(JIJIJ[J)V

    .line 651
    .line 652
    .line 653
    move-object/from16 v35, v33

    .line 654
    .line 655
    goto/16 :goto_1b

    .line 656
    .line 657
    :goto_16
    new-instance v43, Lm0/h;

    .line 658
    .line 659
    const-wide/16 v50, -0x1

    .line 660
    .line 661
    const/16 v52, 0x0

    .line 662
    .line 663
    move/from16 v49, v39

    .line 664
    .line 665
    invoke-direct/range {v43 .. v52}, Lm0/h;-><init>(JIJIJ[J)V

    .line 666
    .line 667
    .line 668
    move-object/from16 v35, v43

    .line 669
    .line 670
    goto :goto_1b

    .line 671
    :cond_22
    move v2, v10

    .line 672
    invoke-interface {v1}, LT/p;->getLength()J

    .line 673
    .line 674
    .line 675
    move-result-wide v12

    .line 676
    cmp-long v3, v6, v22

    .line 677
    .line 678
    if-eqz v3, :cond_24

    .line 679
    .line 680
    cmp-long v3, v6, v18

    .line 681
    .line 682
    if-nez v3, :cond_23

    .line 683
    .line 684
    goto :goto_17

    .line 685
    :cond_23
    move-wide/from16 v26, v4

    .line 686
    .line 687
    int-to-long v4, v14

    .line 688
    mul-long/2addr v4, v6

    .line 689
    sub-long v4, v4, v26

    .line 690
    .line 691
    invoke-static {v4, v5, v11}, Lr/w;->P(JI)J

    .line 692
    .line 693
    .line 694
    move-result-wide v3

    .line 695
    move-wide/from16 v30, v3

    .line 696
    .line 697
    goto :goto_18

    .line 698
    :cond_24
    :goto_17
    move-wide/from16 v30, v20

    .line 699
    .line 700
    :goto_18
    cmp-long v3, v30, v20

    .line 701
    .line 702
    if-nez v3, :cond_25

    .line 703
    .line 704
    goto :goto_15

    .line 705
    :cond_25
    cmp-long v3, v40, v22

    .line 706
    .line 707
    if-eqz v3, :cond_26

    .line 708
    .line 709
    add-long v12, v44, v40

    .line 710
    .line 711
    int-to-long v3, v2

    .line 712
    sub-long v40, v40, v3

    .line 713
    .line 714
    :goto_19
    move-wide/from16 v47, v12

    .line 715
    .line 716
    move-wide/from16 v26, v40

    .line 717
    .line 718
    goto :goto_1a

    .line 719
    :cond_26
    cmp-long v3, v12, v22

    .line 720
    .line 721
    if-eqz v3, :cond_1e

    .line 722
    .line 723
    sub-long v3, v12, v44

    .line 724
    .line 725
    int-to-long v10, v2

    .line 726
    sub-long v40, v3, v10

    .line 727
    .line 728
    goto :goto_19

    .line 729
    :goto_1a
    sget-object v32, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    .line 730
    .line 731
    const-wide/32 v28, 0x7a1200

    .line 732
    .line 733
    .line 734
    invoke-static/range {v26 .. v32}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    .line 735
    .line 736
    .line 737
    move-result-wide v3

    .line 738
    move-wide/from16 v10, v26

    .line 739
    .line 740
    move-object/from16 v5, v32

    .line 741
    .line 742
    invoke-static {v3, v4}, La/a;->k(J)I

    .line 743
    .line 744
    .line 745
    move-result v51

    .line 746
    invoke-static {v10, v11, v6, v7, v5}, La/a;->s(JJLjava/math/RoundingMode;)J

    .line 747
    .line 748
    .line 749
    move-result-wide v3

    .line 750
    invoke-static {v3, v4}, La/a;->k(J)I

    .line 751
    .line 752
    .line 753
    move-result v52

    .line 754
    new-instance v46, Lm0/a;

    .line 755
    .line 756
    int-to-long v2, v2

    .line 757
    add-long v49, v44, v2

    .line 758
    .line 759
    const/16 v53, 0x0

    .line 760
    .line 761
    invoke-direct/range {v46 .. v53}, Lm0/a;-><init>(JJIIZ)V

    .line 762
    .line 763
    .line 764
    move-object/from16 v35, v46

    .line 765
    .line 766
    :goto_1b
    iget-object v2, v0, Lm0/d;->k:Lo/B;

    .line 767
    .line 768
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 769
    .line 770
    .line 771
    move-result-wide v3

    .line 772
    if-eqz v2, :cond_2b

    .line 773
    .line 774
    iget-object v5, v2, Lo/B;->j:[Lo/A;

    .line 775
    .line 776
    array-length v6, v5

    .line 777
    const/4 v7, 0x0

    .line 778
    :goto_1c
    if-ge v7, v6, :cond_2b

    .line 779
    .line 780
    aget-object v10, v5, v7

    .line 781
    .line 782
    instance-of v11, v10, Lh0/l;

    .line 783
    .line 784
    if-eqz v11, :cond_2a

    .line 785
    .line 786
    check-cast v10, Lh0/l;

    .line 787
    .line 788
    if-eqz v2, :cond_28

    .line 789
    .line 790
    iget-object v2, v2, Lo/B;->j:[Lo/A;

    .line 791
    .line 792
    array-length v5, v2

    .line 793
    const/4 v6, 0x0

    .line 794
    :goto_1d
    if-ge v6, v5, :cond_28

    .line 795
    .line 796
    aget-object v7, v2, v6

    .line 797
    .line 798
    instance-of v11, v7, Lh0/n;

    .line 799
    .line 800
    if-eqz v11, :cond_27

    .line 801
    .line 802
    check-cast v7, Lh0/n;

    .line 803
    .line 804
    iget-object v11, v7, Lh0/i;->j:Ljava/lang/String;

    .line 805
    .line 806
    const-string v12, "TLEN"

    .line 807
    .line 808
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    move-result v11

    .line 812
    if-eqz v11, :cond_27

    .line 813
    .line 814
    iget-object v2, v7, Lh0/n;->l:LS0/I;

    .line 815
    .line 816
    const/4 v5, 0x0

    .line 817
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v2

    .line 821
    check-cast v2, Ljava/lang/String;

    .line 822
    .line 823
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 824
    .line 825
    .line 826
    move-result-wide v5

    .line 827
    invoke-static {v5, v6}, Lr/w;->J(J)J

    .line 828
    .line 829
    .line 830
    move-result-wide v5

    .line 831
    goto :goto_1e

    .line 832
    :cond_27
    add-int/lit8 v6, v6, 0x1

    .line 833
    .line 834
    goto :goto_1d

    .line 835
    :cond_28
    move-wide/from16 v5, v20

    .line 836
    .line 837
    :goto_1e
    iget-object v2, v10, Lh0/l;->n:[I

    .line 838
    .line 839
    array-length v2, v2

    .line 840
    add-int/lit8 v7, v2, 0x1

    .line 841
    .line 842
    new-array v11, v7, [J

    .line 843
    .line 844
    new-array v7, v7, [J

    .line 845
    .line 846
    const/16 v24, 0x0

    .line 847
    .line 848
    aput-wide v3, v11, v24

    .line 849
    .line 850
    aput-wide v18, v7, v24

    .line 851
    .line 852
    move-wide/from16 v13, v18

    .line 853
    .line 854
    const/4 v12, 0x1

    .line 855
    :goto_1f
    if-gt v12, v2, :cond_29

    .line 856
    .line 857
    move/from16 v22, v2

    .line 858
    .line 859
    iget v2, v10, Lh0/l;->l:I

    .line 860
    .line 861
    move/from16 v23, v2

    .line 862
    .line 863
    iget-object v2, v10, Lh0/l;->n:[I

    .line 864
    .line 865
    add-int/lit8 v26, v12, -0x1

    .line 866
    .line 867
    aget v2, v2, v26

    .line 868
    .line 869
    add-int v2, v23, v2

    .line 870
    .line 871
    move-wide/from16 v27, v3

    .line 872
    .line 873
    int-to-long v2, v2

    .line 874
    add-long v3, v27, v2

    .line 875
    .line 876
    iget v2, v10, Lh0/l;->m:I

    .line 877
    .line 878
    move/from16 v23, v2

    .line 879
    .line 880
    iget-object v2, v10, Lh0/l;->o:[I

    .line 881
    .line 882
    aget v2, v2, v26

    .line 883
    .line 884
    add-int v2, v23, v2

    .line 885
    .line 886
    move-wide/from16 v26, v3

    .line 887
    .line 888
    int-to-long v2, v2

    .line 889
    add-long/2addr v13, v2

    .line 890
    aput-wide v26, v11, v12

    .line 891
    .line 892
    aput-wide v13, v7, v12

    .line 893
    .line 894
    add-int/lit8 v12, v12, 0x1

    .line 895
    .line 896
    move/from16 v2, v22

    .line 897
    .line 898
    move-wide/from16 v3, v26

    .line 899
    .line 900
    goto :goto_1f

    .line 901
    :cond_29
    new-instance v2, Lm0/c;

    .line 902
    .line 903
    invoke-direct {v2, v5, v6, v11, v7}, Lm0/c;-><init>(J[J[J)V

    .line 904
    .line 905
    .line 906
    goto :goto_20

    .line 907
    :cond_2a
    add-int/lit8 v7, v7, 0x1

    .line 908
    .line 909
    goto/16 :goto_1c

    .line 910
    .line 911
    :cond_2b
    move-object/from16 v2, p2

    .line 912
    .line 913
    :goto_20
    iget-boolean v3, v0, Lm0/d;->r:Z

    .line 914
    .line 915
    if-eqz v3, :cond_2c

    .line 916
    .line 917
    new-instance v2, Lm0/e;

    .line 918
    .line 919
    move-wide/from16 v3, v20

    .line 920
    .line 921
    invoke-direct {v2, v3, v4}, LT/t;-><init>(J)V

    .line 922
    .line 923
    .line 924
    goto :goto_22

    .line 925
    :cond_2c
    if-eqz v2, :cond_2d

    .line 926
    .line 927
    move-object/from16 v35, v2

    .line 928
    .line 929
    goto :goto_21

    .line 930
    :cond_2d
    if-eqz v35, :cond_2e

    .line 931
    .line 932
    goto :goto_21

    .line 933
    :cond_2e
    move-object/from16 v35, p2

    .line 934
    .line 935
    :goto_21
    if-eqz v35, :cond_2f

    .line 936
    .line 937
    invoke-interface/range {v35 .. v35}, LT/C;->f()Z

    .line 938
    .line 939
    .line 940
    move-object/from16 v2, v35

    .line 941
    .line 942
    goto :goto_22

    .line 943
    :cond_2f
    iget-object v2, v9, Lr/o;->a:[B

    .line 944
    .line 945
    const/4 v5, 0x0

    .line 946
    const/4 v10, 0x4

    .line 947
    invoke-interface {v1, v2, v5, v10}, LT/p;->B([BII)V

    .line 948
    .line 949
    .line 950
    invoke-virtual {v9, v5}, Lr/o;->G(I)V

    .line 951
    .line 952
    .line 953
    invoke-virtual {v9}, Lr/o;->h()I

    .line 954
    .line 955
    .line 956
    move-result v2

    .line 957
    invoke-virtual {v8, v2}, LT/A;->a(I)Z

    .line 958
    .line 959
    .line 960
    new-instance v25, Lm0/a;

    .line 961
    .line 962
    invoke-interface {v1}, LT/p;->getLength()J

    .line 963
    .line 964
    .line 965
    move-result-wide v26

    .line 966
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 967
    .line 968
    .line 969
    move-result-wide v28

    .line 970
    iget v2, v8, LT/A;->f:I

    .line 971
    .line 972
    iget v3, v8, LT/A;->b:I

    .line 973
    .line 974
    const/16 v32, 0x0

    .line 975
    .line 976
    move/from16 v30, v2

    .line 977
    .line 978
    move/from16 v31, v3

    .line 979
    .line 980
    invoke-direct/range {v25 .. v32}, Lm0/a;-><init>(JJIIZ)V

    .line 981
    .line 982
    .line 983
    move-object/from16 v2, v25

    .line 984
    .line 985
    :goto_22
    iput-object v2, v0, Lm0/d;->q:Lm0/f;

    .line 986
    .line 987
    iget-object v3, v0, Lm0/d;->g:LT/q;

    .line 988
    .line 989
    invoke-interface {v3, v2}, LT/q;->s(LT/C;)V

    .line 990
    .line 991
    .line 992
    new-instance v2, Lo/m;

    .line 993
    .line 994
    invoke-direct {v2}, Lo/m;-><init>()V

    .line 995
    .line 996
    .line 997
    iget-object v3, v8, LT/A;->d:Ljava/io/Serializable;

    .line 998
    .line 999
    check-cast v3, Ljava/lang/String;

    .line 1000
    .line 1001
    invoke-static {v3}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v3

    .line 1005
    iput-object v3, v2, Lo/m;->m:Ljava/lang/String;

    .line 1006
    .line 1007
    const/16 v3, 0x1000

    .line 1008
    .line 1009
    iput v3, v2, Lo/m;->n:I

    .line 1010
    .line 1011
    iget v3, v8, LT/A;->e:I

    .line 1012
    .line 1013
    iput v3, v2, Lo/m;->B:I

    .line 1014
    .line 1015
    iget v3, v8, LT/A;->c:I

    .line 1016
    .line 1017
    iput v3, v2, Lo/m;->C:I

    .line 1018
    .line 1019
    iget v3, v15, LT/w;->a:I

    .line 1020
    .line 1021
    iput v3, v2, Lo/m;->E:I

    .line 1022
    .line 1023
    iget v3, v15, LT/w;->b:I

    .line 1024
    .line 1025
    iput v3, v2, Lo/m;->F:I

    .line 1026
    .line 1027
    iget-object v3, v0, Lm0/d;->k:Lo/B;

    .line 1028
    .line 1029
    iput-object v3, v2, Lo/m;->k:Lo/B;

    .line 1030
    .line 1031
    iget-object v3, v0, Lm0/d;->q:Lm0/f;

    .line 1032
    .line 1033
    invoke-interface {v3}, Lm0/f;->j()I

    .line 1034
    .line 1035
    .line 1036
    move-result v3

    .line 1037
    const v4, -0x7fffffff

    .line 1038
    .line 1039
    .line 1040
    if-eq v3, v4, :cond_30

    .line 1041
    .line 1042
    iget-object v3, v0, Lm0/d;->q:Lm0/f;

    .line 1043
    .line 1044
    invoke-interface {v3}, Lm0/f;->j()I

    .line 1045
    .line 1046
    .line 1047
    move-result v3

    .line 1048
    iput v3, v2, Lo/m;->h:I

    .line 1049
    .line 1050
    :cond_30
    iget-object v3, v0, Lm0/d;->i:LT/I;

    .line 1051
    .line 1052
    new-instance v4, Lo/n;

    .line 1053
    .line 1054
    invoke-direct {v4, v2}, Lo/n;-><init>(Lo/m;)V

    .line 1055
    .line 1056
    .line 1057
    invoke-interface {v3, v4}, LT/I;->a(Lo/n;)V

    .line 1058
    .line 1059
    .line 1060
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 1061
    .line 1062
    .line 1063
    move-result-wide v2

    .line 1064
    iput-wide v2, v0, Lm0/d;->n:J

    .line 1065
    .line 1066
    goto :goto_23

    .line 1067
    :cond_31
    const/16 p2, 0x0

    .line 1068
    .line 1069
    const-wide/32 v16, 0xf4240

    .line 1070
    .line 1071
    .line 1072
    const-wide/16 v18, 0x0

    .line 1073
    .line 1074
    iget-wide v2, v0, Lm0/d;->n:J

    .line 1075
    .line 1076
    cmp-long v2, v2, v18

    .line 1077
    .line 1078
    if-eqz v2, :cond_32

    .line 1079
    .line 1080
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 1081
    .line 1082
    .line 1083
    move-result-wide v2

    .line 1084
    iget-wide v4, v0, Lm0/d;->n:J

    .line 1085
    .line 1086
    cmp-long v6, v2, v4

    .line 1087
    .line 1088
    if-gez v6, :cond_32

    .line 1089
    .line 1090
    sub-long/2addr v4, v2

    .line 1091
    long-to-int v2, v4

    .line 1092
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 1093
    .line 1094
    .line 1095
    :cond_32
    :goto_23
    iget v2, v0, Lm0/d;->p:I

    .line 1096
    .line 1097
    if-nez v2, :cond_37

    .line 1098
    .line 1099
    invoke-interface {v1}, LT/p;->o()V

    .line 1100
    .line 1101
    .line 1102
    invoke-virtual/range {p0 .. p1}, Lm0/d;->d(LT/p;)Z

    .line 1103
    .line 1104
    .line 1105
    move-result v2

    .line 1106
    if-eqz v2, :cond_33

    .line 1107
    .line 1108
    goto/16 :goto_28

    .line 1109
    .line 1110
    :cond_33
    const/4 v5, 0x0

    .line 1111
    invoke-virtual {v9, v5}, Lr/o;->G(I)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v9}, Lr/o;->h()I

    .line 1115
    .line 1116
    .line 1117
    move-result v2

    .line 1118
    iget v3, v0, Lm0/d;->j:I

    .line 1119
    .line 1120
    int-to-long v3, v3

    .line 1121
    const v5, -0x1f400

    .line 1122
    .line 1123
    .line 1124
    and-int/2addr v5, v2

    .line 1125
    int-to-long v5, v5

    .line 1126
    const-wide/32 v9, -0x1f400

    .line 1127
    .line 1128
    .line 1129
    and-long/2addr v3, v9

    .line 1130
    cmp-long v3, v5, v3

    .line 1131
    .line 1132
    if-nez v3, :cond_34

    .line 1133
    .line 1134
    invoke-static {v2}, LT/b;->j(I)I

    .line 1135
    .line 1136
    .line 1137
    move-result v3

    .line 1138
    const/4 v12, -0x1

    .line 1139
    if-ne v3, v12, :cond_35

    .line 1140
    .line 1141
    :cond_34
    const/4 v11, 0x1

    .line 1142
    goto :goto_24

    .line 1143
    :cond_35
    invoke-virtual {v8, v2}, LT/A;->a(I)Z

    .line 1144
    .line 1145
    .line 1146
    iget-wide v2, v0, Lm0/d;->l:J

    .line 1147
    .line 1148
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    cmp-long v2, v2, v20

    .line 1154
    .line 1155
    if-nez v2, :cond_36

    .line 1156
    .line 1157
    iget-object v2, v0, Lm0/d;->q:Lm0/f;

    .line 1158
    .line 1159
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 1160
    .line 1161
    .line 1162
    move-result-wide v3

    .line 1163
    invoke-interface {v2, v3, v4}, Lm0/f;->b(J)J

    .line 1164
    .line 1165
    .line 1166
    move-result-wide v2

    .line 1167
    iput-wide v2, v0, Lm0/d;->l:J

    .line 1168
    .line 1169
    iget-wide v2, v0, Lm0/d;->a:J

    .line 1170
    .line 1171
    cmp-long v4, v2, v20

    .line 1172
    .line 1173
    if-eqz v4, :cond_36

    .line 1174
    .line 1175
    iget-object v4, v0, Lm0/d;->q:Lm0/f;

    .line 1176
    .line 1177
    move-wide/from16 v5, v18

    .line 1178
    .line 1179
    invoke-interface {v4, v5, v6}, Lm0/f;->b(J)J

    .line 1180
    .line 1181
    .line 1182
    move-result-wide v4

    .line 1183
    iget-wide v6, v0, Lm0/d;->l:J

    .line 1184
    .line 1185
    sub-long/2addr v2, v4

    .line 1186
    add-long/2addr v2, v6

    .line 1187
    iput-wide v2, v0, Lm0/d;->l:J

    .line 1188
    .line 1189
    :cond_36
    iget v2, v8, LT/A;->b:I

    .line 1190
    .line 1191
    iput v2, v0, Lm0/d;->p:I

    .line 1192
    .line 1193
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 1194
    .line 1195
    .line 1196
    move-result-wide v2

    .line 1197
    iget v4, v8, LT/A;->b:I

    .line 1198
    .line 1199
    int-to-long v4, v4

    .line 1200
    add-long/2addr v2, v4

    .line 1201
    iput-wide v2, v0, Lm0/d;->o:J

    .line 1202
    .line 1203
    iget-object v2, v0, Lm0/d;->q:Lm0/f;

    .line 1204
    .line 1205
    instance-of v3, v2, Lm0/b;

    .line 1206
    .line 1207
    if-nez v3, :cond_38

    .line 1208
    .line 1209
    :cond_37
    const/4 v11, 0x1

    .line 1210
    goto :goto_27

    .line 1211
    :cond_38
    check-cast v2, Lm0/b;

    .line 1212
    .line 1213
    iget-wide v3, v0, Lm0/d;->m:J

    .line 1214
    .line 1215
    iget v1, v8, LT/A;->g:I

    .line 1216
    .line 1217
    int-to-long v5, v1

    .line 1218
    add-long/2addr v3, v5

    .line 1219
    mul-long v3, v3, v16

    .line 1220
    .line 1221
    iget v1, v8, LT/A;->c:I

    .line 1222
    .line 1223
    int-to-long v5, v1

    .line 1224
    div-long/2addr v3, v5

    .line 1225
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1226
    .line 1227
    .line 1228
    throw p2

    .line 1229
    :goto_24
    invoke-interface {v1, v11}, LT/p;->q(I)V

    .line 1230
    .line 1231
    .line 1232
    const/4 v5, 0x0

    .line 1233
    iput v5, v0, Lm0/d;->j:I

    .line 1234
    .line 1235
    :goto_25
    const/4 v7, 0x0

    .line 1236
    :goto_26
    const/4 v12, -0x1

    .line 1237
    goto :goto_29

    .line 1238
    :goto_27
    iget-object v2, v0, Lm0/d;->i:LT/I;

    .line 1239
    .line 1240
    iget v3, v0, Lm0/d;->p:I

    .line 1241
    .line 1242
    invoke-interface {v2, v1, v3, v11}, LT/I;->b(Lo/g;IZ)I

    .line 1243
    .line 1244
    .line 1245
    move-result v1

    .line 1246
    const/4 v12, -0x1

    .line 1247
    if-ne v1, v12, :cond_39

    .line 1248
    .line 1249
    :goto_28
    const/4 v7, -0x1

    .line 1250
    goto :goto_26

    .line 1251
    :cond_39
    iget v2, v0, Lm0/d;->p:I

    .line 1252
    .line 1253
    sub-int/2addr v2, v1

    .line 1254
    iput v2, v0, Lm0/d;->p:I

    .line 1255
    .line 1256
    if-lez v2, :cond_3a

    .line 1257
    .line 1258
    goto :goto_25

    .line 1259
    :cond_3a
    iget-object v9, v0, Lm0/d;->i:LT/I;

    .line 1260
    .line 1261
    iget-wide v1, v0, Lm0/d;->m:J

    .line 1262
    .line 1263
    iget-wide v3, v0, Lm0/d;->l:J

    .line 1264
    .line 1265
    mul-long v1, v1, v16

    .line 1266
    .line 1267
    iget v5, v8, LT/A;->c:I

    .line 1268
    .line 1269
    int-to-long v5, v5

    .line 1270
    div-long/2addr v1, v5

    .line 1271
    add-long v10, v1, v3

    .line 1272
    .line 1273
    iget v13, v8, LT/A;->b:I

    .line 1274
    .line 1275
    const/4 v14, 0x0

    .line 1276
    const/4 v15, 0x0

    .line 1277
    const/4 v12, 0x1

    .line 1278
    invoke-interface/range {v9 .. v15}, LT/I;->d(JIIILT/H;)V

    .line 1279
    .line 1280
    .line 1281
    iget-wide v1, v0, Lm0/d;->m:J

    .line 1282
    .line 1283
    iget v3, v8, LT/A;->g:I

    .line 1284
    .line 1285
    int-to-long v3, v3

    .line 1286
    add-long/2addr v1, v3

    .line 1287
    iput-wide v1, v0, Lm0/d;->m:J

    .line 1288
    .line 1289
    const/4 v5, 0x0

    .line 1290
    iput v5, v0, Lm0/d;->p:I

    .line 1291
    .line 1292
    move v7, v5

    .line 1293
    goto :goto_26

    .line 1294
    :goto_29
    if-ne v7, v12, :cond_3c

    .line 1295
    .line 1296
    iget-object v1, v0, Lm0/d;->q:Lm0/f;

    .line 1297
    .line 1298
    instance-of v2, v1, Lm0/b;

    .line 1299
    .line 1300
    if-eqz v2, :cond_3c

    .line 1301
    .line 1302
    iget-wide v2, v0, Lm0/d;->m:J

    .line 1303
    .line 1304
    iget-wide v4, v0, Lm0/d;->l:J

    .line 1305
    .line 1306
    mul-long v2, v2, v16

    .line 1307
    .line 1308
    iget v6, v8, LT/A;->c:I

    .line 1309
    .line 1310
    int-to-long v8, v6

    .line 1311
    div-long/2addr v2, v8

    .line 1312
    add-long/2addr v2, v4

    .line 1313
    invoke-interface {v1}, LT/C;->k()J

    .line 1314
    .line 1315
    .line 1316
    move-result-wide v4

    .line 1317
    cmp-long v1, v4, v2

    .line 1318
    .line 1319
    if-nez v1, :cond_3b

    .line 1320
    .line 1321
    goto :goto_2a

    .line 1322
    :cond_3b
    iget-object v1, v0, Lm0/d;->q:Lm0/f;

    .line 1323
    .line 1324
    check-cast v1, Lm0/b;

    .line 1325
    .line 1326
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1327
    .line 1328
    .line 1329
    throw p2

    .line 1330
    :cond_3c
    :goto_2a
    return v7
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
