.class public final Ln0/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;
.implements LT/C;


# instance fields
.field public A:[Ln0/m;

.field public B:[[J

.field public C:I

.field public D:J

.field public E:I

.field public F:Li0/a;

.field public final a:Lq0/j;

.field public final b:I

.field public final c:Lr/o;

.field public final d:Lr/o;

.field public final e:Lr/o;

.field public final f:Lr/o;

.field public final g:Ljava/util/ArrayDeque;

.field public final h:Ln0/p;

.field public final i:Ljava/util/ArrayList;

.field public j:LS0/Z;

.field public k:I

.field public l:I

.field public m:J

.field public n:I

.field public o:Lr/o;

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:J

.field public x:Z

.field public y:J

.field public z:LT/q;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lq0/j;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln0/n;->a:Lq0/j;

    .line 5
    .line 6
    iput p2, p0, Ln0/n;->b:I

    .line 7
    .line 8
    sget-object p1, LS0/I;->k:LS0/G;

    .line 9
    .line 10
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 11
    .line 12
    iput-object p1, p0, Ln0/n;->j:LS0/Z;

    .line 13
    .line 14
    and-int/lit8 p1, p2, 0x4

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p1, v0

    .line 22
    :goto_0
    iput p1, p0, Ln0/n;->k:I

    .line 23
    .line 24
    new-instance p1, Ln0/p;

    .line 25
    .line 26
    invoke-direct {p1}, Ln0/p;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Ln0/n;->h:Ln0/p;

    .line 30
    .line 31
    new-instance p1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Ln0/n;->i:Ljava/util/ArrayList;

    .line 37
    .line 38
    new-instance p1, Lr/o;

    .line 39
    .line 40
    const/16 v1, 0x10

    .line 41
    .line 42
    invoke-direct {p1, v1}, Lr/o;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Ln0/n;->f:Lr/o;

    .line 46
    .line 47
    new-instance p1, Ljava/util/ArrayDeque;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Ln0/n;->g:Ljava/util/ArrayDeque;

    .line 53
    .line 54
    new-instance p1, Lr/o;

    .line 55
    .line 56
    sget-object v1, Ls/o;->a:[B

    .line 57
    .line 58
    invoke-direct {p1, v1}, Lr/o;-><init>([B)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Ln0/n;->c:Lr/o;

    .line 62
    .line 63
    new-instance p1, Lr/o;

    .line 64
    .line 65
    const/4 v1, 0x5

    .line 66
    invoke-direct {p1, v1}, Lr/o;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Ln0/n;->d:Lr/o;

    .line 70
    .line 71
    new-instance p1, Lr/o;

    .line 72
    .line 73
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, Ln0/n;->e:Lr/o;

    .line 77
    .line 78
    const/4 p1, -0x1

    .line 79
    iput p1, p0, Ln0/n;->p:I

    .line 80
    .line 81
    sget-object p1, LT/q;->g:LB/k;

    .line 82
    .line 83
    iput-object p1, p0, Ln0/n;->z:LT/q;

    .line 84
    .line 85
    new-array p1, v0, [Ln0/m;

    .line 86
    .line 87
    iput-object p1, p0, Ln0/n;->A:[Ln0/m;

    .line 88
    .line 89
    and-int/lit8 p1, p2, 0x20

    .line 90
    .line 91
    if-nez p1, :cond_1

    .line 92
    .line 93
    const/4 v0, 0x1

    .line 94
    :cond_1
    iput-boolean v0, p0, Ln0/n;->t:Z

    .line 95
    .line 96
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 8

    .line 1
    iget-object v0, p0, Ln0/n;->g:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Ln0/n;->n:I

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Ln0/n;->p:I

    .line 11
    .line 12
    iput v0, p0, Ln0/n;->q:I

    .line 13
    .line 14
    iput v0, p0, Ln0/n;->r:I

    .line 15
    .line 16
    iput v0, p0, Ln0/n;->s:I

    .line 17
    .line 18
    iget v2, p0, Ln0/n;->b:I

    .line 19
    .line 20
    and-int/lit8 v2, v2, 0x20

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    move v2, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v2, v0

    .line 28
    :goto_0
    iput-boolean v2, p0, Ln0/n;->t:Z

    .line 29
    .line 30
    const-wide/16 v4, 0x0

    .line 31
    .line 32
    cmp-long p1, p1, v4

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    iget p1, p0, Ln0/n;->k:I

    .line 37
    .line 38
    const/4 p2, 0x3

    .line 39
    if-eq p1, p2, :cond_1

    .line 40
    .line 41
    iput v0, p0, Ln0/n;->k:I

    .line 42
    .line 43
    iput v0, p0, Ln0/n;->n:I

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object p1, p0, Ln0/n;->h:Ln0/p;

    .line 47
    .line 48
    iget-object p2, p1, Ln0/p;->a:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 51
    .line 52
    .line 53
    iput v0, p1, Ln0/p;->b:I

    .line 54
    .line 55
    iget-object p1, p0, Ln0/n;->i:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    iget-object p1, p0, Ln0/n;->A:[Ln0/m;

    .line 62
    .line 63
    array-length p2, p1

    .line 64
    move v2, v0

    .line 65
    :goto_1
    if-ge v2, p2, :cond_7

    .line 66
    .line 67
    aget-object v4, p1, v2

    .line 68
    .line 69
    iget-object v5, v4, Ln0/m;->b:Ln0/u;

    .line 70
    .line 71
    iget-object v6, v5, Ln0/u;->f:[J

    .line 72
    .line 73
    invoke-static {v6, p3, p4, v0}, Lr/w;->e([JJZ)I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    :goto_2
    if-ltz v6, :cond_4

    .line 78
    .line 79
    iget-object v7, v5, Ln0/u;->g:[I

    .line 80
    .line 81
    aget v7, v7, v6

    .line 82
    .line 83
    and-int/2addr v7, v3

    .line 84
    if-eqz v7, :cond_3

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_3
    add-int/lit8 v6, v6, -0x1

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move v6, v1

    .line 91
    :goto_3
    if-ne v6, v1, :cond_5

    .line 92
    .line 93
    invoke-virtual {v5, p3, p4}, Ln0/u;->a(J)I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    :cond_5
    iput v6, v4, Ln0/m;->e:I

    .line 98
    .line 99
    iget-object v4, v4, Ln0/m;->d:LT/J;

    .line 100
    .line 101
    if-eqz v4, :cond_6

    .line 102
    .line 103
    iput-boolean v0, v4, LT/J;->b:Z

    .line 104
    .line 105
    iput v0, v4, LT/J;->c:I

    .line 106
    .line 107
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_7
    return-void
.end method

.method public final c(LT/q;)V
    .locals 2

    .line 1
    iget v0, p0, Ln0/n;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LC/p;

    .line 8
    .line 9
    iget-object v1, p0, Ln0/n;->a:Lq0/j;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LC/p;-><init>(LT/q;Lq0/j;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_0
    iput-object p1, p0, Ln0/n;->z:LT/q;

    .line 16
    .line 17
    return-void
.end method

.method public final e()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/n;->j:LS0/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final g(LT/p;)Z
    .locals 3

    .line 1
    iget v0, p0, Ln0/n;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    invoke-static {p1, v2, v0}, Ln0/q;->k(LT/p;ZZ)LT/G;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-static {p1}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    sget-object v0, LS0/I;->k:LS0/G;

    .line 24
    .line 25
    sget-object v0, LS0/Z;->n:LS0/Z;

    .line 26
    .line 27
    :goto_1
    iput-object v0, p0, Ln0/n;->j:LS0/Z;

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    return v2
.end method

.method public final h(J)LT/B;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v0, Ln0/n;->A:[Ln0/m;

    .line 6
    .line 7
    array-length v4, v3

    .line 8
    sget-object v5, LT/D;->c:LT/D;

    .line 9
    .line 10
    if-nez v4, :cond_0

    .line 11
    .line 12
    new-instance v1, LT/B;

    .line 13
    .line 14
    invoke-direct {v1, v5, v5}, LT/B;-><init>(LT/D;LT/D;)V

    .line 15
    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    iget v4, v0, Ln0/n;->C:I

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v9, -0x1

    .line 22
    const-wide/16 v10, -0x1

    .line 23
    .line 24
    if-eq v4, v9, :cond_5

    .line 25
    .line 26
    aget-object v3, v3, v4

    .line 27
    .line 28
    iget-object v3, v3, Ln0/m;->b:Ln0/u;

    .line 29
    .line 30
    iget-object v4, v3, Ln0/u;->f:[J

    .line 31
    .line 32
    invoke-static {v4, v1, v2, v6}, Lr/w;->e([JJZ)I

    .line 33
    .line 34
    .line 35
    move-result v12

    .line 36
    :goto_0
    if-ltz v12, :cond_2

    .line 37
    .line 38
    iget-object v13, v3, Ln0/u;->g:[I

    .line 39
    .line 40
    aget v13, v13, v12

    .line 41
    .line 42
    and-int/lit8 v13, v13, 0x1

    .line 43
    .line 44
    if-eqz v13, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    add-int/lit8 v12, v12, -0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    move v12, v9

    .line 51
    :goto_1
    if-ne v12, v9, :cond_3

    .line 52
    .line 53
    invoke-virtual {v3, v1, v2}, Ln0/u;->a(J)I

    .line 54
    .line 55
    .line 56
    move-result v12

    .line 57
    :cond_3
    iget-object v13, v3, Ln0/u;->c:[J

    .line 58
    .line 59
    if-ne v12, v9, :cond_4

    .line 60
    .line 61
    new-instance v1, LT/B;

    .line 62
    .line 63
    invoke-direct {v1, v5, v5}, LT/B;-><init>(LT/D;LT/D;)V

    .line 64
    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_4
    aget-wide v14, v4, v12

    .line 68
    .line 69
    aget-wide v16, v13, v12

    .line 70
    .line 71
    cmp-long v5, v14, v1

    .line 72
    .line 73
    if-gez v5, :cond_6

    .line 74
    .line 75
    iget v5, v3, Ln0/u;->b:I

    .line 76
    .line 77
    add-int/lit8 v5, v5, -0x1

    .line 78
    .line 79
    if-ge v12, v5, :cond_6

    .line 80
    .line 81
    invoke-virtual {v3, v1, v2}, Ln0/u;->a(J)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eq v1, v9, :cond_6

    .line 86
    .line 87
    if-eq v1, v12, :cond_6

    .line 88
    .line 89
    aget-wide v2, v4, v1

    .line 90
    .line 91
    aget-wide v10, v13, v1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    const-wide v16, 0x7fffffffffffffffL

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    move-wide v14, v1

    .line 100
    :cond_6
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    :goto_2
    move v1, v6

    .line 106
    move-wide/from16 v4, v16

    .line 107
    .line 108
    :goto_3
    iget-object v12, v0, Ln0/n;->A:[Ln0/m;

    .line 109
    .line 110
    array-length v13, v12

    .line 111
    if-ge v1, v13, :cond_11

    .line 112
    .line 113
    iget v13, v0, Ln0/n;->C:I

    .line 114
    .line 115
    if-eq v1, v13, :cond_10

    .line 116
    .line 117
    aget-object v12, v12, v1

    .line 118
    .line 119
    iget-object v12, v12, Ln0/m;->b:Ln0/u;

    .line 120
    .line 121
    iget-object v13, v12, Ln0/u;->c:[J

    .line 122
    .line 123
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    iget-object v7, v12, Ln0/u;->g:[I

    .line 129
    .line 130
    iget-object v8, v12, Ln0/u;->f:[J

    .line 131
    .line 132
    invoke-static {v8, v14, v15, v6}, Lr/w;->e([JJZ)I

    .line 133
    .line 134
    .line 135
    move-result v18

    .line 136
    :goto_4
    if-ltz v18, :cond_8

    .line 137
    .line 138
    aget v19, v7, v18

    .line 139
    .line 140
    and-int/lit8 v19, v19, 0x1

    .line 141
    .line 142
    if-eqz v19, :cond_7

    .line 143
    .line 144
    move/from16 v6, v18

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_7
    add-int/lit8 v18, v18, -0x1

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_8
    move v6, v9

    .line 151
    :goto_5
    if-ne v6, v9, :cond_9

    .line 152
    .line 153
    invoke-virtual {v12, v14, v15}, Ln0/u;->a(J)I

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    :cond_9
    if-ne v6, v9, :cond_a

    .line 158
    .line 159
    move-wide/from16 p1, v10

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_a
    move-wide/from16 p1, v10

    .line 163
    .line 164
    aget-wide v9, v13, v6

    .line 165
    .line 166
    invoke-static {v9, v10, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 167
    .line 168
    .line 169
    move-result-wide v4

    .line 170
    :goto_6
    cmp-long v6, v2, v16

    .line 171
    .line 172
    if-eqz v6, :cond_f

    .line 173
    .line 174
    const/4 v6, 0x0

    .line 175
    invoke-static {v8, v2, v3, v6}, Lr/w;->e([JJZ)I

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    :goto_7
    if-ltz v8, :cond_c

    .line 180
    .line 181
    aget v9, v7, v8

    .line 182
    .line 183
    and-int/lit8 v9, v9, 0x1

    .line 184
    .line 185
    if-eqz v9, :cond_b

    .line 186
    .line 187
    :goto_8
    const/4 v7, -0x1

    .line 188
    goto :goto_9

    .line 189
    :cond_b
    add-int/lit8 v8, v8, -0x1

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_c
    const/4 v8, -0x1

    .line 193
    goto :goto_8

    .line 194
    :goto_9
    if-ne v8, v7, :cond_d

    .line 195
    .line 196
    invoke-virtual {v12, v2, v3}, Ln0/u;->a(J)I

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    :cond_d
    if-ne v8, v7, :cond_e

    .line 201
    .line 202
    move-wide/from16 v10, p1

    .line 203
    .line 204
    goto :goto_a

    .line 205
    :cond_e
    aget-wide v8, v13, v8

    .line 206
    .line 207
    move-wide/from16 v10, p1

    .line 208
    .line 209
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 210
    .line 211
    .line 212
    move-result-wide v10

    .line 213
    goto :goto_a

    .line 214
    :cond_f
    move-wide/from16 v10, p1

    .line 215
    .line 216
    const/4 v6, 0x0

    .line 217
    const/4 v7, -0x1

    .line 218
    goto :goto_a

    .line 219
    :cond_10
    move v7, v9

    .line 220
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    :goto_a
    add-int/lit8 v1, v1, 0x1

    .line 226
    .line 227
    move v9, v7

    .line 228
    goto :goto_3

    .line 229
    :cond_11
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    new-instance v1, LT/D;

    .line 235
    .line 236
    invoke-direct {v1, v14, v15, v4, v5}, LT/D;-><init>(JJ)V

    .line 237
    .line 238
    .line 239
    cmp-long v4, v2, v16

    .line 240
    .line 241
    if-nez v4, :cond_12

    .line 242
    .line 243
    new-instance v2, LT/B;

    .line 244
    .line 245
    invoke-direct {v2, v1, v1}, LT/B;-><init>(LT/D;LT/D;)V

    .line 246
    .line 247
    .line 248
    return-object v2

    .line 249
    :cond_12
    new-instance v4, LT/D;

    .line 250
    .line 251
    invoke-direct {v4, v2, v3, v10, v11}, LT/D;-><init>(JJ)V

    .line 252
    .line 253
    .line 254
    new-instance v2, LT/B;

    .line 255
    .line 256
    invoke-direct {v2, v1, v4}, LT/B;-><init>(LT/D;LT/D;)V

    .line 257
    .line 258
    .line 259
    return-object v2
.end method

.method public final i(LT/p;LT/s;)I
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    :cond_0
    iget v3, v1, Ln0/n;->k:I

    .line 8
    .line 9
    iget-object v5, v1, Ln0/n;->g:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    iget v6, v1, Ln0/n;->b:I

    .line 12
    .line 13
    iget-object v8, v1, Ln0/n;->e:Lr/o;

    .line 14
    .line 15
    const/4 v11, 0x0

    .line 16
    const/4 v15, 0x4

    .line 17
    const-wide/16 v16, -0x1

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v10, 0x2

    .line 21
    const/4 v4, 0x1

    .line 22
    if-eqz v3, :cond_44

    .line 23
    .line 24
    const-wide/32 v19, 0x40000

    .line 25
    .line 26
    .line 27
    if-eq v3, v4, :cond_35

    .line 28
    .line 29
    const-wide/16 v21, 0x8

    .line 30
    .line 31
    if-eq v3, v10, :cond_19

    .line 32
    .line 33
    const/4 v5, 0x3

    .line 34
    if-ne v3, v5, :cond_18

    .line 35
    .line 36
    iget-object v3, v1, Ln0/n;->h:Ln0/p;

    .line 37
    .line 38
    iget-object v6, v3, Ln0/p;->a:Ljava/util/ArrayList;

    .line 39
    .line 40
    iget v8, v3, Ln0/p;->b:I

    .line 41
    .line 42
    if-eqz v8, :cond_14

    .line 43
    .line 44
    if-eq v8, v4, :cond_12

    .line 45
    .line 46
    const/16 v7, 0xb01

    .line 47
    .line 48
    const/16 v24, 0x8

    .line 49
    .line 50
    const/16 v12, 0xb00

    .line 51
    .line 52
    const/16 v4, 0x890

    .line 53
    .line 54
    if-eq v8, v10, :cond_d

    .line 55
    .line 56
    if-ne v8, v5, :cond_c

    .line 57
    .line 58
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 59
    .line 60
    .line 61
    move-result-wide v16

    .line 62
    invoke-interface {v0}, LT/p;->getLength()J

    .line 63
    .line 64
    .line 65
    move-result-wide v18

    .line 66
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 67
    .line 68
    .line 69
    move-result-wide v20

    .line 70
    sub-long v18, v18, v20

    .line 71
    .line 72
    iget v3, v3, Ln0/p;->c:I

    .line 73
    .line 74
    int-to-long v13, v3

    .line 75
    sub-long v13, v18, v13

    .line 76
    .line 77
    long-to-int v3, v13

    .line 78
    new-instance v13, Lr/o;

    .line 79
    .line 80
    invoke-direct {v13, v3}, Lr/o;-><init>(I)V

    .line 81
    .line 82
    .line 83
    iget-object v14, v13, Lr/o;->a:[B

    .line 84
    .line 85
    invoke-interface {v0, v14, v9, v3}, LT/p;->readFully([BII)V

    .line 86
    .line 87
    .line 88
    move v0, v9

    .line 89
    :goto_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-ge v0, v3, :cond_b

    .line 94
    .line 95
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Ln0/o;

    .line 100
    .line 101
    iget-wide v8, v3, Ln0/o;->a:J

    .line 102
    .line 103
    sub-long v8, v8, v16

    .line 104
    .line 105
    long-to-int v8, v8

    .line 106
    invoke-virtual {v13, v8}, Lr/o;->G(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v13, v15}, Lr/o;->H(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v13}, Lr/o;->j()I

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 117
    .line 118
    invoke-virtual {v13, v8, v9}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v14

    .line 122
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 123
    .line 124
    .line 125
    move-result v19

    .line 126
    move/from16 v28, v15

    .line 127
    .line 128
    sparse-switch v19, :sswitch_data_0

    .line 129
    .line 130
    .line 131
    :goto_1
    const/4 v14, -0x1

    .line 132
    goto :goto_3

    .line 133
    :sswitch_0
    const-string v15, "Super_SlowMotion_BGM"

    .line 134
    .line 135
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    if-nez v14, :cond_1

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_1
    move/from16 v14, v28

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :sswitch_1
    const-string v15, "Super_SlowMotion_Deflickering_On"

    .line 146
    .line 147
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v14

    .line 151
    if-nez v14, :cond_2

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_2
    move v14, v5

    .line 155
    goto :goto_3

    .line 156
    :sswitch_2
    const-string v15, "Super_SlowMotion_Data"

    .line 157
    .line 158
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    if-nez v14, :cond_3

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    move v14, v10

    .line 166
    goto :goto_3

    .line 167
    :sswitch_3
    const-string v15, "Super_SlowMotion_Edit_Data"

    .line 168
    .line 169
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v14

    .line 173
    if-nez v14, :cond_4

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_4
    const/4 v14, 0x1

    .line 177
    goto :goto_3

    .line 178
    :sswitch_4
    const-string v15, "SlowMotion_Data"

    .line 179
    .line 180
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    if-nez v14, :cond_5

    .line 185
    .line 186
    :goto_2
    goto :goto_1

    .line 187
    :cond_5
    const/4 v14, 0x0

    .line 188
    :goto_3
    packed-switch v14, :pswitch_data_0

    .line 189
    .line 190
    .line 191
    const-string v0, "Invalid SEF name"

    .line 192
    .line 193
    invoke-static {v11, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    throw v0

    .line 198
    :pswitch_0
    move v14, v7

    .line 199
    goto :goto_4

    .line 200
    :pswitch_1
    const/16 v14, 0xb04

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :pswitch_2
    move v14, v12

    .line 204
    goto :goto_4

    .line 205
    :pswitch_3
    const/16 v14, 0xb03

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :pswitch_4
    move v14, v4

    .line 209
    :goto_4
    iget v3, v3, Ln0/o;->b:I

    .line 210
    .line 211
    add-int/lit8 v8, v8, 0x8

    .line 212
    .line 213
    sub-int/2addr v3, v8

    .line 214
    if-eq v14, v4, :cond_7

    .line 215
    .line 216
    if-eq v14, v12, :cond_a

    .line 217
    .line 218
    if-eq v14, v7, :cond_a

    .line 219
    .line 220
    const/16 v3, 0xb03

    .line 221
    .line 222
    if-eq v14, v3, :cond_a

    .line 223
    .line 224
    const/16 v8, 0xb04

    .line 225
    .line 226
    if-ne v14, v8, :cond_6

    .line 227
    .line 228
    goto/16 :goto_6

    .line 229
    .line 230
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 231
    .line 232
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :cond_7
    new-instance v15, Ljava/util/ArrayList;

    .line 237
    .line 238
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v13, v3, v9}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    sget-object v9, Ln0/p;->e:LH/p;

    .line 246
    .line 247
    invoke-virtual {v9, v3}, LH/p;->k(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    const/4 v9, 0x0

    .line 252
    :goto_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 253
    .line 254
    .line 255
    move-result v14

    .line 256
    if-ge v9, v14, :cond_9

    .line 257
    .line 258
    sget-object v14, Ln0/p;->d:LH/p;

    .line 259
    .line 260
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v18

    .line 264
    move-object/from16 v8, v18

    .line 265
    .line 266
    check-cast v8, Ljava/lang/CharSequence;

    .line 267
    .line 268
    invoke-virtual {v14, v8}, LH/p;->k(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 273
    .line 274
    .line 275
    move-result v14

    .line 276
    if-ne v14, v5, :cond_8

    .line 277
    .line 278
    const/4 v14, 0x0

    .line 279
    :try_start_0
    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v18

    .line 283
    check-cast v18, Ljava/lang/String;

    .line 284
    .line 285
    invoke-static/range {v18 .. v18}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v31

    .line 289
    const/4 v14, 0x1

    .line 290
    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v21

    .line 294
    check-cast v21, Ljava/lang/String;

    .line 295
    .line 296
    invoke-static/range {v21 .. v21}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 297
    .line 298
    .line 299
    move-result-wide v33

    .line 300
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    check-cast v8, Ljava/lang/String;

    .line 305
    .line 306
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 307
    .line 308
    .line 309
    move-result v8

    .line 310
    const/16 v27, 0x1

    .line 311
    .line 312
    add-int/lit8 v8, v8, -0x1

    .line 313
    .line 314
    shl-int v30, v27, v8

    .line 315
    .line 316
    new-instance v29, Li0/b;

    .line 317
    .line 318
    invoke-direct/range {v29 .. v34}, Li0/b;-><init>(IJJ)V

    .line 319
    .line 320
    .line 321
    move-object/from16 v8, v29

    .line 322
    .line 323
    invoke-virtual {v15, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 324
    .line 325
    .line 326
    add-int/lit8 v9, v9, 0x1

    .line 327
    .line 328
    goto :goto_5

    .line 329
    :catch_0
    move-exception v0

    .line 330
    invoke-static {v0, v11}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    throw v0

    .line 335
    :cond_8
    invoke-static {v11, v11}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    throw v0

    .line 340
    :cond_9
    new-instance v3, Li0/c;

    .line 341
    .line 342
    invoke-direct {v3, v15}, Li0/c;-><init>(Ljava/util/ArrayList;)V

    .line 343
    .line 344
    .line 345
    iget-object v8, v1, Ln0/n;->i:Ljava/util/ArrayList;

    .line 346
    .line 347
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    :cond_a
    :goto_6
    add-int/lit8 v0, v0, 0x1

    .line 351
    .line 352
    move/from16 v15, v28

    .line 353
    .line 354
    const/4 v9, 0x0

    .line 355
    goto/16 :goto_0

    .line 356
    .line 357
    :cond_b
    const-wide/16 v8, 0x0

    .line 358
    .line 359
    iput-wide v8, v2, LT/s;->a:J

    .line 360
    .line 361
    :goto_7
    const/4 v0, 0x1

    .line 362
    goto/16 :goto_c

    .line 363
    .line 364
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 365
    .line 366
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 367
    .line 368
    .line 369
    throw v0

    .line 370
    :cond_d
    invoke-interface {v0}, LT/p;->getLength()J

    .line 371
    .line 372
    .line 373
    move-result-wide v8

    .line 374
    iget v11, v3, Ln0/p;->c:I

    .line 375
    .line 376
    add-int/lit8 v11, v11, -0x14

    .line 377
    .line 378
    new-instance v13, Lr/o;

    .line 379
    .line 380
    invoke-direct {v13, v11}, Lr/o;-><init>(I)V

    .line 381
    .line 382
    .line 383
    iget-object v14, v13, Lr/o;->a:[B

    .line 384
    .line 385
    const/4 v15, 0x0

    .line 386
    invoke-interface {v0, v14, v15, v11}, LT/p;->readFully([BII)V

    .line 387
    .line 388
    .line 389
    const/4 v0, 0x0

    .line 390
    :goto_8
    div-int/lit8 v15, v11, 0xc

    .line 391
    .line 392
    if-ge v0, v15, :cond_10

    .line 393
    .line 394
    invoke-virtual {v13, v10}, Lr/o;->H(I)V

    .line 395
    .line 396
    .line 397
    iget-object v15, v13, Lr/o;->a:[B

    .line 398
    .line 399
    iget v14, v13, Lr/o;->b:I

    .line 400
    .line 401
    move/from16 v29, v10

    .line 402
    .line 403
    add-int/lit8 v10, v14, 0x1

    .line 404
    .line 405
    iput v10, v13, Lr/o;->b:I

    .line 406
    .line 407
    aget-byte v5, v15, v14

    .line 408
    .line 409
    and-int/lit16 v5, v5, 0xff

    .line 410
    .line 411
    add-int/lit8 v14, v14, 0x2

    .line 412
    .line 413
    iput v14, v13, Lr/o;->b:I

    .line 414
    .line 415
    aget-byte v10, v15, v10

    .line 416
    .line 417
    and-int/lit16 v10, v10, 0xff

    .line 418
    .line 419
    shl-int/lit8 v10, v10, 0x8

    .line 420
    .line 421
    or-int/2addr v5, v10

    .line 422
    int-to-short v5, v5

    .line 423
    if-eq v5, v4, :cond_e

    .line 424
    .line 425
    if-eq v5, v12, :cond_e

    .line 426
    .line 427
    if-eq v5, v7, :cond_e

    .line 428
    .line 429
    const/16 v10, 0xb03

    .line 430
    .line 431
    const/16 v14, 0xb04

    .line 432
    .line 433
    if-eq v5, v10, :cond_f

    .line 434
    .line 435
    if-eq v5, v14, :cond_f

    .line 436
    .line 437
    move/from16 v5, v24

    .line 438
    .line 439
    invoke-virtual {v13, v5}, Lr/o;->H(I)V

    .line 440
    .line 441
    .line 442
    move/from16 v17, v11

    .line 443
    .line 444
    goto :goto_9

    .line 445
    :cond_e
    const/16 v10, 0xb03

    .line 446
    .line 447
    const/16 v14, 0xb04

    .line 448
    .line 449
    :cond_f
    iget v5, v3, Ln0/p;->c:I

    .line 450
    .line 451
    int-to-long v4, v5

    .line 452
    sub-long v4, v8, v4

    .line 453
    .line 454
    invoke-virtual {v13}, Lr/o;->j()I

    .line 455
    .line 456
    .line 457
    move-result v7

    .line 458
    move/from16 v17, v11

    .line 459
    .line 460
    int-to-long v10, v7

    .line 461
    sub-long/2addr v4, v10

    .line 462
    invoke-virtual {v13}, Lr/o;->j()I

    .line 463
    .line 464
    .line 465
    move-result v7

    .line 466
    new-instance v10, Ln0/o;

    .line 467
    .line 468
    invoke-direct {v10, v4, v5, v7}, Ln0/o;-><init>(JI)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    :goto_9
    add-int/lit8 v0, v0, 0x1

    .line 475
    .line 476
    move/from16 v11, v17

    .line 477
    .line 478
    move/from16 v10, v29

    .line 479
    .line 480
    const/16 v4, 0x890

    .line 481
    .line 482
    const/4 v5, 0x3

    .line 483
    const/16 v7, 0xb01

    .line 484
    .line 485
    const/16 v24, 0x8

    .line 486
    .line 487
    goto :goto_8

    .line 488
    :cond_10
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 489
    .line 490
    .line 491
    move-result v0

    .line 492
    if-eqz v0, :cond_11

    .line 493
    .line 494
    const-wide/16 v8, 0x0

    .line 495
    .line 496
    iput-wide v8, v2, LT/s;->a:J

    .line 497
    .line 498
    const/4 v14, 0x0

    .line 499
    goto/16 :goto_7

    .line 500
    .line 501
    :cond_11
    const/4 v0, 0x3

    .line 502
    iput v0, v3, Ln0/p;->b:I

    .line 503
    .line 504
    const/4 v14, 0x0

    .line 505
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    check-cast v0, Ln0/o;

    .line 510
    .line 511
    iget-wide v3, v0, Ln0/o;->a:J

    .line 512
    .line 513
    iput-wide v3, v2, LT/s;->a:J

    .line 514
    .line 515
    goto/16 :goto_7

    .line 516
    .line 517
    :cond_12
    move v14, v9

    .line 518
    move/from16 v29, v10

    .line 519
    .line 520
    new-instance v4, Lr/o;

    .line 521
    .line 522
    const/16 v5, 0x8

    .line 523
    .line 524
    invoke-direct {v4, v5}, Lr/o;-><init>(I)V

    .line 525
    .line 526
    .line 527
    iget-object v6, v4, Lr/o;->a:[B

    .line 528
    .line 529
    invoke-interface {v0, v6, v14, v5}, LT/p;->readFully([BII)V

    .line 530
    .line 531
    .line 532
    invoke-virtual {v4}, Lr/o;->j()I

    .line 533
    .line 534
    .line 535
    move-result v6

    .line 536
    add-int/2addr v6, v5

    .line 537
    iput v6, v3, Ln0/p;->c:I

    .line 538
    .line 539
    invoke-virtual {v4}, Lr/o;->h()I

    .line 540
    .line 541
    .line 542
    move-result v4

    .line 543
    const v5, 0x53454654

    .line 544
    .line 545
    .line 546
    if-eq v4, v5, :cond_13

    .line 547
    .line 548
    const-wide/16 v8, 0x0

    .line 549
    .line 550
    iput-wide v8, v2, LT/s;->a:J

    .line 551
    .line 552
    goto/16 :goto_7

    .line 553
    .line 554
    :cond_13
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 555
    .line 556
    .line 557
    move-result-wide v4

    .line 558
    iget v0, v3, Ln0/p;->c:I

    .line 559
    .line 560
    add-int/lit8 v0, v0, -0xc

    .line 561
    .line 562
    int-to-long v6, v0

    .line 563
    sub-long/2addr v4, v6

    .line 564
    iput-wide v4, v2, LT/s;->a:J

    .line 565
    .line 566
    move/from16 v0, v29

    .line 567
    .line 568
    iput v0, v3, Ln0/p;->b:I

    .line 569
    .line 570
    goto/16 :goto_7

    .line 571
    .line 572
    :cond_14
    invoke-interface {v0}, LT/p;->getLength()J

    .line 573
    .line 574
    .line 575
    move-result-wide v4

    .line 576
    cmp-long v0, v4, v16

    .line 577
    .line 578
    if-eqz v0, :cond_16

    .line 579
    .line 580
    cmp-long v0, v4, v21

    .line 581
    .line 582
    if-gez v0, :cond_15

    .line 583
    .line 584
    goto :goto_a

    .line 585
    :cond_15
    sub-long v4, v4, v21

    .line 586
    .line 587
    goto :goto_b

    .line 588
    :cond_16
    :goto_a
    const-wide/16 v4, 0x0

    .line 589
    .line 590
    :goto_b
    iput-wide v4, v2, LT/s;->a:J

    .line 591
    .line 592
    const/4 v0, 0x1

    .line 593
    iput v0, v3, Ln0/p;->b:I

    .line 594
    .line 595
    :goto_c
    iget-wide v2, v2, LT/s;->a:J

    .line 596
    .line 597
    const-wide/16 v25, 0x0

    .line 598
    .line 599
    cmp-long v2, v2, v25

    .line 600
    .line 601
    if-nez v2, :cond_17

    .line 602
    .line 603
    const/4 v14, 0x0

    .line 604
    iput v14, v1, Ln0/n;->k:I

    .line 605
    .line 606
    iput v14, v1, Ln0/n;->n:I

    .line 607
    .line 608
    return v0

    .line 609
    :cond_17
    move v9, v0

    .line 610
    goto/16 :goto_1e

    .line 611
    .line 612
    :cond_18
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 613
    .line 614
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 615
    .line 616
    .line 617
    throw v0

    .line 618
    :cond_19
    move/from16 v28, v15

    .line 619
    .line 620
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 621
    .line 622
    .line 623
    move-result-wide v3

    .line 624
    iget v5, v1, Ln0/n;->p:I

    .line 625
    .line 626
    const/4 v7, -0x1

    .line 627
    if-ne v5, v7, :cond_24

    .line 628
    .line 629
    const/4 v5, 0x0

    .line 630
    const/4 v7, -0x1

    .line 631
    const/4 v12, -0x1

    .line 632
    const/4 v13, 0x1

    .line 633
    const/4 v15, 0x1

    .line 634
    const-wide v16, 0x7fffffffffffffffL

    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    const-wide v30, 0x7fffffffffffffffL

    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    const-wide v32, 0x7fffffffffffffffL

    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    const-wide v34, 0x7fffffffffffffffL

    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    :goto_d
    iget-object v9, v1, Ln0/n;->A:[Ln0/m;

    .line 655
    .line 656
    array-length v10, v9

    .line 657
    if-ge v5, v10, :cond_21

    .line 658
    .line 659
    aget-object v9, v9, v5

    .line 660
    .line 661
    iget v10, v9, Ln0/m;->e:I

    .line 662
    .line 663
    iget-object v9, v9, Ln0/m;->b:Ln0/u;

    .line 664
    .line 665
    iget v14, v9, Ln0/u;->b:I

    .line 666
    .line 667
    if-ne v10, v14, :cond_1a

    .line 668
    .line 669
    goto :goto_10

    .line 670
    :cond_1a
    iget-object v9, v9, Ln0/u;->c:[J

    .line 671
    .line 672
    aget-wide v36, v9, v10

    .line 673
    .line 674
    iget-object v9, v1, Ln0/n;->B:[[J

    .line 675
    .line 676
    sget v14, Lr/w;->a:I

    .line 677
    .line 678
    aget-object v9, v9, v5

    .line 679
    .line 680
    aget-wide v38, v9, v10

    .line 681
    .line 682
    sub-long v36, v36, v3

    .line 683
    .line 684
    const-wide/16 v25, 0x0

    .line 685
    .line 686
    cmp-long v9, v36, v25

    .line 687
    .line 688
    if-ltz v9, :cond_1c

    .line 689
    .line 690
    cmp-long v9, v36, v19

    .line 691
    .line 692
    if-ltz v9, :cond_1b

    .line 693
    .line 694
    goto :goto_e

    .line 695
    :cond_1b
    const/4 v9, 0x0

    .line 696
    goto :goto_f

    .line 697
    :cond_1c
    :goto_e
    const/4 v9, 0x1

    .line 698
    :goto_f
    if-nez v9, :cond_1d

    .line 699
    .line 700
    if-nez v15, :cond_1e

    .line 701
    .line 702
    :cond_1d
    if-ne v9, v15, :cond_1f

    .line 703
    .line 704
    cmp-long v10, v36, v32

    .line 705
    .line 706
    if-gez v10, :cond_1f

    .line 707
    .line 708
    :cond_1e
    move v12, v5

    .line 709
    move v15, v9

    .line 710
    move-wide/from16 v32, v36

    .line 711
    .line 712
    move-wide/from16 v30, v38

    .line 713
    .line 714
    :cond_1f
    cmp-long v10, v38, v16

    .line 715
    .line 716
    if-gez v10, :cond_20

    .line 717
    .line 718
    move v7, v5

    .line 719
    move v13, v9

    .line 720
    move-wide/from16 v16, v38

    .line 721
    .line 722
    :cond_20
    :goto_10
    add-int/lit8 v5, v5, 0x1

    .line 723
    .line 724
    goto :goto_d

    .line 725
    :cond_21
    cmp-long v5, v16, v34

    .line 726
    .line 727
    if-eqz v5, :cond_22

    .line 728
    .line 729
    if-eqz v13, :cond_22

    .line 730
    .line 731
    const-wide/32 v9, 0xa00000

    .line 732
    .line 733
    .line 734
    add-long v16, v16, v9

    .line 735
    .line 736
    cmp-long v5, v30, v16

    .line 737
    .line 738
    if-gez v5, :cond_23

    .line 739
    .line 740
    :cond_22
    move v7, v12

    .line 741
    :cond_23
    iput v7, v1, Ln0/n;->p:I

    .line 742
    .line 743
    const/4 v5, -0x1

    .line 744
    if-ne v7, v5, :cond_24

    .line 745
    .line 746
    move/from16 v23, v5

    .line 747
    .line 748
    goto/16 :goto_27

    .line 749
    .line 750
    :cond_24
    iget-object v5, v1, Ln0/n;->A:[Ln0/m;

    .line 751
    .line 752
    iget v7, v1, Ln0/n;->p:I

    .line 753
    .line 754
    aget-object v5, v5, v7

    .line 755
    .line 756
    iget-object v7, v5, Ln0/m;->c:LT/I;

    .line 757
    .line 758
    iget-object v9, v5, Ln0/m;->a:Ln0/r;

    .line 759
    .line 760
    iget-object v10, v5, Ln0/m;->b:Ln0/u;

    .line 761
    .line 762
    iget v12, v5, Ln0/m;->e:I

    .line 763
    .line 764
    iget-object v13, v10, Ln0/u;->c:[J

    .line 765
    .line 766
    aget-wide v14, v13, v12

    .line 767
    .line 768
    move/from16 v16, v12

    .line 769
    .line 770
    iget-wide v11, v1, Ln0/n;->y:J

    .line 771
    .line 772
    add-long/2addr v14, v11

    .line 773
    iget-object v11, v10, Ln0/u;->d:[I

    .line 774
    .line 775
    aget v11, v11, v16

    .line 776
    .line 777
    iget-object v12, v5, Ln0/m;->d:LT/J;

    .line 778
    .line 779
    sub-long v3, v14, v3

    .line 780
    .line 781
    iget v13, v1, Ln0/n;->q:I

    .line 782
    .line 783
    move-wide/from16 v30, v3

    .line 784
    .line 785
    int-to-long v3, v13

    .line 786
    add-long v3, v30, v3

    .line 787
    .line 788
    const-wide/16 v25, 0x0

    .line 789
    .line 790
    cmp-long v13, v3, v25

    .line 791
    .line 792
    if-ltz v13, :cond_34

    .line 793
    .line 794
    cmp-long v13, v3, v19

    .line 795
    .line 796
    if-ltz v13, :cond_25

    .line 797
    .line 798
    goto/16 :goto_17

    .line 799
    .line 800
    :cond_25
    iget v2, v9, Ln0/r;->h:I

    .line 801
    .line 802
    iget-object v15, v9, Ln0/r;->g:Lo/n;

    .line 803
    .line 804
    const/4 v14, 0x1

    .line 805
    if-ne v2, v14, :cond_26

    .line 806
    .line 807
    add-long v3, v3, v21

    .line 808
    .line 809
    add-int/lit8 v11, v11, -0x8

    .line 810
    .line 811
    :cond_26
    long-to-int v2, v3

    .line 812
    invoke-interface {v0, v2}, LT/p;->q(I)V

    .line 813
    .line 814
    .line 815
    iget-object v2, v15, Lo/n;->n:Ljava/lang/String;

    .line 816
    .line 817
    const-string v3, "video/avc"

    .line 818
    .line 819
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 820
    .line 821
    .line 822
    move-result v2

    .line 823
    const/4 v14, 0x1

    .line 824
    if-nez v2, :cond_27

    .line 825
    .line 826
    iput-boolean v14, v1, Ln0/n;->t:Z

    .line 827
    .line 828
    :cond_27
    iget v2, v9, Ln0/r;->k:I

    .line 829
    .line 830
    if-eqz v2, :cond_2c

    .line 831
    .line 832
    iget-object v3, v1, Ln0/n;->d:Lr/o;

    .line 833
    .line 834
    iget-object v4, v3, Lr/o;->a:[B

    .line 835
    .line 836
    const/16 v18, 0x0

    .line 837
    .line 838
    aput-byte v18, v4, v18

    .line 839
    .line 840
    aput-byte v18, v4, v14

    .line 841
    .line 842
    const/16 v29, 0x2

    .line 843
    .line 844
    aput-byte v18, v4, v29

    .line 845
    .line 846
    add-int/lit8 v8, v2, 0x1

    .line 847
    .line 848
    rsub-int/lit8 v15, v2, 0x4

    .line 849
    .line 850
    :goto_11
    iget v2, v1, Ln0/n;->r:I

    .line 851
    .line 852
    if-ge v2, v11, :cond_2b

    .line 853
    .line 854
    iget v2, v1, Ln0/n;->s:I

    .line 855
    .line 856
    if-nez v2, :cond_2a

    .line 857
    .line 858
    invoke-interface {v0, v4, v15, v8}, LT/p;->readFully([BII)V

    .line 859
    .line 860
    .line 861
    iget v2, v1, Ln0/n;->q:I

    .line 862
    .line 863
    add-int/2addr v2, v8

    .line 864
    iput v2, v1, Ln0/n;->q:I

    .line 865
    .line 866
    const/4 v14, 0x0

    .line 867
    invoke-virtual {v3, v14}, Lr/o;->G(I)V

    .line 868
    .line 869
    .line 870
    invoke-virtual {v3}, Lr/o;->h()I

    .line 871
    .line 872
    .line 873
    move-result v2

    .line 874
    const/4 v9, 0x1

    .line 875
    if-lt v2, v9, :cond_29

    .line 876
    .line 877
    add-int/lit8 v2, v2, -0x1

    .line 878
    .line 879
    iput v2, v1, Ln0/n;->s:I

    .line 880
    .line 881
    iget-object v2, v1, Ln0/n;->c:Lr/o;

    .line 882
    .line 883
    invoke-virtual {v2, v14}, Lr/o;->G(I)V

    .line 884
    .line 885
    .line 886
    move/from16 v13, v28

    .line 887
    .line 888
    invoke-interface {v7, v2, v13, v14}, LT/I;->c(Lr/o;II)V

    .line 889
    .line 890
    .line 891
    invoke-interface {v7, v3, v9, v14}, LT/I;->c(Lr/o;II)V

    .line 892
    .line 893
    .line 894
    iget v2, v1, Ln0/n;->r:I

    .line 895
    .line 896
    add-int/lit8 v2, v2, 0x5

    .line 897
    .line 898
    iput v2, v1, Ln0/n;->r:I

    .line 899
    .line 900
    add-int/2addr v11, v15

    .line 901
    iget-boolean v2, v1, Ln0/n;->t:Z

    .line 902
    .line 903
    if-nez v2, :cond_28

    .line 904
    .line 905
    aget-byte v2, v4, v13

    .line 906
    .line 907
    invoke-static {v2}, Ls/o;->c(B)Z

    .line 908
    .line 909
    .line 910
    move-result v2

    .line 911
    if-eqz v2, :cond_28

    .line 912
    .line 913
    iput-boolean v9, v1, Ln0/n;->t:Z

    .line 914
    .line 915
    :cond_28
    :goto_12
    const/16 v28, 0x4

    .line 916
    .line 917
    goto :goto_11

    .line 918
    :cond_29
    const-string v0, "Invalid NAL length"

    .line 919
    .line 920
    const/4 v13, 0x0

    .line 921
    invoke-static {v13, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    throw v0

    .line 926
    :cond_2a
    const/4 v14, 0x0

    .line 927
    invoke-interface {v7, v0, v2, v14}, LT/I;->b(Lo/g;IZ)I

    .line 928
    .line 929
    .line 930
    move-result v2

    .line 931
    iget v9, v1, Ln0/n;->q:I

    .line 932
    .line 933
    add-int/2addr v9, v2

    .line 934
    iput v9, v1, Ln0/n;->q:I

    .line 935
    .line 936
    iget v9, v1, Ln0/n;->r:I

    .line 937
    .line 938
    add-int/2addr v9, v2

    .line 939
    iput v9, v1, Ln0/n;->r:I

    .line 940
    .line 941
    iget v9, v1, Ln0/n;->s:I

    .line 942
    .line 943
    sub-int/2addr v9, v2

    .line 944
    iput v9, v1, Ln0/n;->s:I

    .line 945
    .line 946
    goto :goto_12

    .line 947
    :cond_2b
    move/from16 v34, v11

    .line 948
    .line 949
    goto :goto_14

    .line 950
    :cond_2c
    const-string v2, "audio/ac4"

    .line 951
    .line 952
    iget-object v3, v15, Lo/n;->n:Ljava/lang/String;

    .line 953
    .line 954
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 955
    .line 956
    .line 957
    move-result v2

    .line 958
    if-eqz v2, :cond_2e

    .line 959
    .line 960
    iget v2, v1, Ln0/n;->r:I

    .line 961
    .line 962
    if-nez v2, :cond_2d

    .line 963
    .line 964
    invoke-static {v11, v8}, LT/b;->i(ILr/o;)V

    .line 965
    .line 966
    .line 967
    const/4 v2, 0x7

    .line 968
    const/4 v14, 0x0

    .line 969
    invoke-interface {v7, v8, v2, v14}, LT/I;->c(Lr/o;II)V

    .line 970
    .line 971
    .line 972
    iget v3, v1, Ln0/n;->r:I

    .line 973
    .line 974
    add-int/2addr v3, v2

    .line 975
    iput v3, v1, Ln0/n;->r:I

    .line 976
    .line 977
    :cond_2d
    add-int/lit8 v11, v11, 0x7

    .line 978
    .line 979
    goto :goto_13

    .line 980
    :cond_2e
    if-eqz v12, :cond_2f

    .line 981
    .line 982
    invoke-virtual {v12, v0}, LT/J;->c(LT/p;)V

    .line 983
    .line 984
    .line 985
    :cond_2f
    :goto_13
    iget v2, v1, Ln0/n;->r:I

    .line 986
    .line 987
    if-ge v2, v11, :cond_2b

    .line 988
    .line 989
    sub-int v2, v11, v2

    .line 990
    .line 991
    const/4 v14, 0x0

    .line 992
    invoke-interface {v7, v0, v2, v14}, LT/I;->b(Lo/g;IZ)I

    .line 993
    .line 994
    .line 995
    move-result v2

    .line 996
    iget v3, v1, Ln0/n;->q:I

    .line 997
    .line 998
    add-int/2addr v3, v2

    .line 999
    iput v3, v1, Ln0/n;->q:I

    .line 1000
    .line 1001
    iget v3, v1, Ln0/n;->r:I

    .line 1002
    .line 1003
    add-int/2addr v3, v2

    .line 1004
    iput v3, v1, Ln0/n;->r:I

    .line 1005
    .line 1006
    iget v3, v1, Ln0/n;->s:I

    .line 1007
    .line 1008
    sub-int/2addr v3, v2

    .line 1009
    iput v3, v1, Ln0/n;->s:I

    .line 1010
    .line 1011
    goto :goto_13

    .line 1012
    :goto_14
    iget-object v0, v10, Ln0/u;->f:[J

    .line 1013
    .line 1014
    aget-wide v31, v0, v16

    .line 1015
    .line 1016
    iget-object v0, v10, Ln0/u;->g:[I

    .line 1017
    .line 1018
    aget v0, v0, v16

    .line 1019
    .line 1020
    iget-boolean v2, v1, Ln0/n;->t:Z

    .line 1021
    .line 1022
    if-nez v2, :cond_30

    .line 1023
    .line 1024
    const/high16 v2, 0x4000000

    .line 1025
    .line 1026
    or-int/2addr v0, v2

    .line 1027
    :cond_30
    move/from16 v33, v0

    .line 1028
    .line 1029
    if-eqz v12, :cond_31

    .line 1030
    .line 1031
    const/16 v36, 0x0

    .line 1032
    .line 1033
    const/16 v37, 0x0

    .line 1034
    .line 1035
    move-object/from16 v30, v12

    .line 1036
    .line 1037
    move/from16 v35, v34

    .line 1038
    .line 1039
    move/from16 v34, v33

    .line 1040
    .line 1041
    move-wide/from16 v32, v31

    .line 1042
    .line 1043
    move-object/from16 v31, v7

    .line 1044
    .line 1045
    invoke-virtual/range {v30 .. v37}, LT/J;->b(LT/I;JIIILT/H;)V

    .line 1046
    .line 1047
    .line 1048
    move-object/from16 v2, v30

    .line 1049
    .line 1050
    move-object/from16 v0, v31

    .line 1051
    .line 1052
    const/16 v27, 0x1

    .line 1053
    .line 1054
    add-int/lit8 v12, v16, 0x1

    .line 1055
    .line 1056
    iget v3, v10, Ln0/u;->b:I

    .line 1057
    .line 1058
    if-ne v12, v3, :cond_32

    .line 1059
    .line 1060
    const/4 v13, 0x0

    .line 1061
    invoke-virtual {v2, v0, v13}, LT/J;->a(LT/I;LT/H;)V

    .line 1062
    .line 1063
    .line 1064
    goto :goto_15

    .line 1065
    :cond_31
    move-object v0, v7

    .line 1066
    const/16 v27, 0x1

    .line 1067
    .line 1068
    const/16 v35, 0x0

    .line 1069
    .line 1070
    const/16 v36, 0x0

    .line 1071
    .line 1072
    move-object/from16 v30, v0

    .line 1073
    .line 1074
    invoke-interface/range {v30 .. v36}, LT/I;->d(JIIILT/H;)V

    .line 1075
    .line 1076
    .line 1077
    :cond_32
    :goto_15
    iget v0, v5, Ln0/m;->e:I

    .line 1078
    .line 1079
    add-int/lit8 v0, v0, 0x1

    .line 1080
    .line 1081
    iput v0, v5, Ln0/m;->e:I

    .line 1082
    .line 1083
    const/4 v5, -0x1

    .line 1084
    iput v5, v1, Ln0/n;->p:I

    .line 1085
    .line 1086
    const/4 v14, 0x0

    .line 1087
    iput v14, v1, Ln0/n;->q:I

    .line 1088
    .line 1089
    iput v14, v1, Ln0/n;->r:I

    .line 1090
    .line 1091
    iput v14, v1, Ln0/n;->s:I

    .line 1092
    .line 1093
    and-int/lit8 v0, v6, 0x20

    .line 1094
    .line 1095
    if-nez v0, :cond_33

    .line 1096
    .line 1097
    const/4 v4, 0x1

    .line 1098
    goto :goto_16

    .line 1099
    :cond_33
    move v4, v14

    .line 1100
    :goto_16
    iput-boolean v4, v1, Ln0/n;->t:Z

    .line 1101
    .line 1102
    return v14

    .line 1103
    :cond_34
    :goto_17
    iput-wide v14, v2, LT/s;->a:J

    .line 1104
    .line 1105
    const/16 v27, 0x1

    .line 1106
    .line 1107
    return v27

    .line 1108
    :cond_35
    iget-wide v3, v1, Ln0/n;->m:J

    .line 1109
    .line 1110
    iget v6, v1, Ln0/n;->n:I

    .line 1111
    .line 1112
    int-to-long v6, v6

    .line 1113
    sub-long/2addr v3, v6

    .line 1114
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 1115
    .line 1116
    .line 1117
    move-result-wide v6

    .line 1118
    add-long/2addr v6, v3

    .line 1119
    iget-object v8, v1, Ln0/n;->o:Lr/o;

    .line 1120
    .line 1121
    if-eqz v8, :cond_3e

    .line 1122
    .line 1123
    iget-object v9, v8, Lr/o;->a:[B

    .line 1124
    .line 1125
    iget v10, v1, Ln0/n;->n:I

    .line 1126
    .line 1127
    long-to-int v3, v3

    .line 1128
    invoke-interface {v0, v9, v10, v3}, LT/p;->readFully([BII)V

    .line 1129
    .line 1130
    .line 1131
    iget v3, v1, Ln0/n;->l:I

    .line 1132
    .line 1133
    const v4, 0x66747970

    .line 1134
    .line 1135
    .line 1136
    if-ne v3, v4, :cond_3d

    .line 1137
    .line 1138
    const/4 v9, 0x1

    .line 1139
    iput-boolean v9, v1, Ln0/n;->u:Z

    .line 1140
    .line 1141
    const/16 v5, 0x8

    .line 1142
    .line 1143
    invoke-virtual {v8, v5}, Lr/o;->G(I)V

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual {v8}, Lr/o;->h()I

    .line 1147
    .line 1148
    .line 1149
    move-result v3

    .line 1150
    const v4, 0x71742020

    .line 1151
    .line 1152
    .line 1153
    const v5, 0x68656963

    .line 1154
    .line 1155
    .line 1156
    if-eq v3, v5, :cond_37

    .line 1157
    .line 1158
    if-eq v3, v4, :cond_36

    .line 1159
    .line 1160
    const/4 v3, 0x0

    .line 1161
    goto :goto_18

    .line 1162
    :cond_36
    const/4 v3, 0x1

    .line 1163
    goto :goto_18

    .line 1164
    :cond_37
    const/4 v3, 0x2

    .line 1165
    :goto_18
    if-eqz v3, :cond_38

    .line 1166
    .line 1167
    goto :goto_1a

    .line 1168
    :cond_38
    const/4 v13, 0x4

    .line 1169
    invoke-virtual {v8, v13}, Lr/o;->H(I)V

    .line 1170
    .line 1171
    .line 1172
    :cond_39
    invoke-virtual {v8}, Lr/o;->a()I

    .line 1173
    .line 1174
    .line 1175
    move-result v3

    .line 1176
    if-lez v3, :cond_3c

    .line 1177
    .line 1178
    invoke-virtual {v8}, Lr/o;->h()I

    .line 1179
    .line 1180
    .line 1181
    move-result v3

    .line 1182
    if-eq v3, v5, :cond_3b

    .line 1183
    .line 1184
    if-eq v3, v4, :cond_3a

    .line 1185
    .line 1186
    const/4 v3, 0x0

    .line 1187
    goto :goto_19

    .line 1188
    :cond_3a
    const/4 v3, 0x1

    .line 1189
    goto :goto_19

    .line 1190
    :cond_3b
    const/4 v3, 0x2

    .line 1191
    :goto_19
    if-eqz v3, :cond_39

    .line 1192
    .line 1193
    goto :goto_1a

    .line 1194
    :cond_3c
    const/4 v3, 0x0

    .line 1195
    :goto_1a
    iput v3, v1, Ln0/n;->E:I

    .line 1196
    .line 1197
    goto :goto_1b

    .line 1198
    :cond_3d
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1199
    .line 1200
    .line 1201
    move-result v3

    .line 1202
    if-nez v3, :cond_40

    .line 1203
    .line 1204
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v3

    .line 1208
    check-cast v3, Ls/b;

    .line 1209
    .line 1210
    new-instance v4, Ls/c;

    .line 1211
    .line 1212
    iget v5, v1, Ln0/n;->l:I

    .line 1213
    .line 1214
    invoke-direct {v4, v5, v8}, Ls/c;-><init>(ILr/o;)V

    .line 1215
    .line 1216
    .line 1217
    iget-object v3, v3, Ls/b;->m:Ljava/util/ArrayList;

    .line 1218
    .line 1219
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1220
    .line 1221
    .line 1222
    goto :goto_1b

    .line 1223
    :cond_3e
    iget-boolean v5, v1, Ln0/n;->u:Z

    .line 1224
    .line 1225
    if-nez v5, :cond_3f

    .line 1226
    .line 1227
    iget v5, v1, Ln0/n;->l:I

    .line 1228
    .line 1229
    const v8, 0x6d646174

    .line 1230
    .line 1231
    .line 1232
    if-ne v5, v8, :cond_3f

    .line 1233
    .line 1234
    const/4 v9, 0x1

    .line 1235
    iput v9, v1, Ln0/n;->E:I

    .line 1236
    .line 1237
    :cond_3f
    cmp-long v5, v3, v19

    .line 1238
    .line 1239
    if-gez v5, :cond_41

    .line 1240
    .line 1241
    long-to-int v3, v3

    .line 1242
    invoke-interface {v0, v3}, LT/p;->q(I)V

    .line 1243
    .line 1244
    .line 1245
    :cond_40
    :goto_1b
    const/4 v3, 0x0

    .line 1246
    goto :goto_1c

    .line 1247
    :cond_41
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 1248
    .line 1249
    .line 1250
    move-result-wide v8

    .line 1251
    add-long/2addr v8, v3

    .line 1252
    iput-wide v8, v2, LT/s;->a:J

    .line 1253
    .line 1254
    const/4 v3, 0x1

    .line 1255
    :goto_1c
    invoke-virtual {v1, v6, v7}, Ln0/n;->l(J)V

    .line 1256
    .line 1257
    .line 1258
    iget-boolean v4, v1, Ln0/n;->v:Z

    .line 1259
    .line 1260
    if-eqz v4, :cond_42

    .line 1261
    .line 1262
    const/4 v9, 0x1

    .line 1263
    iput-boolean v9, v1, Ln0/n;->x:Z

    .line 1264
    .line 1265
    iget-wide v3, v1, Ln0/n;->w:J

    .line 1266
    .line 1267
    iput-wide v3, v2, LT/s;->a:J

    .line 1268
    .line 1269
    const/4 v14, 0x0

    .line 1270
    iput-boolean v14, v1, Ln0/n;->v:Z

    .line 1271
    .line 1272
    const/4 v3, 0x1

    .line 1273
    :cond_42
    if-eqz v3, :cond_43

    .line 1274
    .line 1275
    iget v3, v1, Ln0/n;->k:I

    .line 1276
    .line 1277
    const/4 v4, 0x2

    .line 1278
    if-eq v3, v4, :cond_43

    .line 1279
    .line 1280
    const/4 v9, 0x1

    .line 1281
    goto :goto_1d

    .line 1282
    :cond_43
    const/4 v9, 0x0

    .line 1283
    :goto_1d
    if-eqz v9, :cond_0

    .line 1284
    .line 1285
    const/4 v9, 0x1

    .line 1286
    :goto_1e
    return v9

    .line 1287
    :cond_44
    move v9, v4

    .line 1288
    iget v3, v1, Ln0/n;->n:I

    .line 1289
    .line 1290
    iget-object v4, v1, Ln0/n;->f:Lr/o;

    .line 1291
    .line 1292
    if-nez v3, :cond_48

    .line 1293
    .line 1294
    iget-object v3, v4, Lr/o;->a:[B

    .line 1295
    .line 1296
    const/16 v7, 0x8

    .line 1297
    .line 1298
    const/4 v14, 0x0

    .line 1299
    invoke-interface {v0, v3, v14, v7, v9}, LT/p;->g([BIIZ)Z

    .line 1300
    .line 1301
    .line 1302
    move-result v3

    .line 1303
    if-nez v3, :cond_47

    .line 1304
    .line 1305
    iget v3, v1, Ln0/n;->E:I

    .line 1306
    .line 1307
    const/4 v4, 0x2

    .line 1308
    if-ne v3, v4, :cond_46

    .line 1309
    .line 1310
    and-int/lit8 v3, v6, 0x2

    .line 1311
    .line 1312
    if-eqz v3, :cond_46

    .line 1313
    .line 1314
    iget-object v3, v1, Ln0/n;->z:LT/q;

    .line 1315
    .line 1316
    const/4 v4, 0x4

    .line 1317
    invoke-interface {v3, v14, v4}, LT/q;->E(II)LT/I;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v3

    .line 1321
    iget-object v4, v1, Ln0/n;->F:Li0/a;

    .line 1322
    .line 1323
    if-nez v4, :cond_45

    .line 1324
    .line 1325
    const/4 v11, 0x0

    .line 1326
    goto :goto_1f

    .line 1327
    :cond_45
    new-instance v11, Lo/B;

    .line 1328
    .line 1329
    const/4 v9, 0x1

    .line 1330
    new-array v5, v9, [Lo/A;

    .line 1331
    .line 1332
    aput-object v4, v5, v14

    .line 1333
    .line 1334
    invoke-direct {v11, v5}, Lo/B;-><init>([Lo/A;)V

    .line 1335
    .line 1336
    .line 1337
    :goto_1f
    new-instance v4, Lo/m;

    .line 1338
    .line 1339
    invoke-direct {v4}, Lo/m;-><init>()V

    .line 1340
    .line 1341
    .line 1342
    iput-object v11, v4, Lo/m;->k:Lo/B;

    .line 1343
    .line 1344
    invoke-static {v4, v3}, LB/z;->p(Lo/m;LT/I;)V

    .line 1345
    .line 1346
    .line 1347
    iget-object v3, v1, Ln0/n;->z:LT/q;

    .line 1348
    .line 1349
    invoke-interface {v3}, LT/q;->k()V

    .line 1350
    .line 1351
    .line 1352
    iget-object v3, v1, Ln0/n;->z:LT/q;

    .line 1353
    .line 1354
    new-instance v4, LT/t;

    .line 1355
    .line 1356
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    invoke-direct {v4, v5, v6}, LT/t;-><init>(J)V

    .line 1362
    .line 1363
    .line 1364
    invoke-interface {v3, v4}, LT/q;->s(LT/C;)V

    .line 1365
    .line 1366
    .line 1367
    :cond_46
    const/4 v9, 0x0

    .line 1368
    goto/16 :goto_26

    .line 1369
    .line 1370
    :cond_47
    const/16 v7, 0x8

    .line 1371
    .line 1372
    iput v7, v1, Ln0/n;->n:I

    .line 1373
    .line 1374
    const/4 v14, 0x0

    .line 1375
    invoke-virtual {v4, v14}, Lr/o;->G(I)V

    .line 1376
    .line 1377
    .line 1378
    invoke-virtual {v4}, Lr/o;->w()J

    .line 1379
    .line 1380
    .line 1381
    move-result-wide v6

    .line 1382
    iput-wide v6, v1, Ln0/n;->m:J

    .line 1383
    .line 1384
    invoke-virtual {v4}, Lr/o;->h()I

    .line 1385
    .line 1386
    .line 1387
    move-result v3

    .line 1388
    iput v3, v1, Ln0/n;->l:I

    .line 1389
    .line 1390
    :cond_48
    iget-wide v6, v1, Ln0/n;->m:J

    .line 1391
    .line 1392
    const-wide/16 v9, 0x1

    .line 1393
    .line 1394
    cmp-long v3, v6, v9

    .line 1395
    .line 1396
    if-nez v3, :cond_49

    .line 1397
    .line 1398
    iget-object v3, v4, Lr/o;->a:[B

    .line 1399
    .line 1400
    const/16 v7, 0x8

    .line 1401
    .line 1402
    invoke-interface {v0, v3, v7, v7}, LT/p;->readFully([BII)V

    .line 1403
    .line 1404
    .line 1405
    iget v3, v1, Ln0/n;->n:I

    .line 1406
    .line 1407
    add-int/2addr v3, v7

    .line 1408
    iput v3, v1, Ln0/n;->n:I

    .line 1409
    .line 1410
    invoke-virtual {v4}, Lr/o;->z()J

    .line 1411
    .line 1412
    .line 1413
    move-result-wide v6

    .line 1414
    iput-wide v6, v1, Ln0/n;->m:J

    .line 1415
    .line 1416
    goto :goto_20

    .line 1417
    :cond_49
    const-wide/16 v25, 0x0

    .line 1418
    .line 1419
    cmp-long v3, v6, v25

    .line 1420
    .line 1421
    if-nez v3, :cond_4b

    .line 1422
    .line 1423
    invoke-interface {v0}, LT/p;->getLength()J

    .line 1424
    .line 1425
    .line 1426
    move-result-wide v6

    .line 1427
    cmp-long v3, v6, v16

    .line 1428
    .line 1429
    if-nez v3, :cond_4a

    .line 1430
    .line 1431
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v3

    .line 1435
    check-cast v3, Ls/b;

    .line 1436
    .line 1437
    if-eqz v3, :cond_4a

    .line 1438
    .line 1439
    iget-wide v6, v3, Ls/b;->l:J

    .line 1440
    .line 1441
    :cond_4a
    cmp-long v3, v6, v16

    .line 1442
    .line 1443
    if-eqz v3, :cond_4b

    .line 1444
    .line 1445
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 1446
    .line 1447
    .line 1448
    move-result-wide v9

    .line 1449
    sub-long/2addr v6, v9

    .line 1450
    iget v3, v1, Ln0/n;->n:I

    .line 1451
    .line 1452
    int-to-long v9, v3

    .line 1453
    add-long/2addr v6, v9

    .line 1454
    iput-wide v6, v1, Ln0/n;->m:J

    .line 1455
    .line 1456
    :cond_4b
    :goto_20
    iget-wide v6, v1, Ln0/n;->m:J

    .line 1457
    .line 1458
    iget v3, v1, Ln0/n;->n:I

    .line 1459
    .line 1460
    int-to-long v9, v3

    .line 1461
    cmp-long v6, v6, v9

    .line 1462
    .line 1463
    if-ltz v6, :cond_56

    .line 1464
    .line 1465
    iget v6, v1, Ln0/n;->l:I

    .line 1466
    .line 1467
    const v7, 0x6d6f6f76

    .line 1468
    .line 1469
    .line 1470
    const v9, 0x68646c72    # 4.3148E24f

    .line 1471
    .line 1472
    .line 1473
    const v10, 0x6d657461

    .line 1474
    .line 1475
    .line 1476
    if-eq v6, v7, :cond_4c

    .line 1477
    .line 1478
    const v7, 0x7472616b

    .line 1479
    .line 1480
    .line 1481
    if-eq v6, v7, :cond_4c

    .line 1482
    .line 1483
    const v7, 0x6d646961

    .line 1484
    .line 1485
    .line 1486
    if-eq v6, v7, :cond_4c

    .line 1487
    .line 1488
    const v7, 0x6d696e66

    .line 1489
    .line 1490
    .line 1491
    if-eq v6, v7, :cond_4c

    .line 1492
    .line 1493
    const v7, 0x7374626c

    .line 1494
    .line 1495
    .line 1496
    if-eq v6, v7, :cond_4c

    .line 1497
    .line 1498
    const v7, 0x65647473

    .line 1499
    .line 1500
    .line 1501
    if-eq v6, v7, :cond_4c

    .line 1502
    .line 1503
    if-eq v6, v10, :cond_4c

    .line 1504
    .line 1505
    const v7, 0x65647664

    .line 1506
    .line 1507
    .line 1508
    if-ne v6, v7, :cond_4d

    .line 1509
    .line 1510
    :cond_4c
    const/4 v3, 0x1

    .line 1511
    goto/16 :goto_24

    .line 1512
    .line 1513
    :cond_4d
    const v5, 0x6d646864

    .line 1514
    .line 1515
    .line 1516
    if-eq v6, v5, :cond_4e

    .line 1517
    .line 1518
    const v5, 0x6d766864

    .line 1519
    .line 1520
    .line 1521
    if-eq v6, v5, :cond_4e

    .line 1522
    .line 1523
    if-eq v6, v9, :cond_4e

    .line 1524
    .line 1525
    const v5, 0x73747364

    .line 1526
    .line 1527
    .line 1528
    if-eq v6, v5, :cond_4e

    .line 1529
    .line 1530
    const v5, 0x73747473

    .line 1531
    .line 1532
    .line 1533
    if-eq v6, v5, :cond_4e

    .line 1534
    .line 1535
    const v5, 0x73747373

    .line 1536
    .line 1537
    .line 1538
    if-eq v6, v5, :cond_4e

    .line 1539
    .line 1540
    const v5, 0x63747473

    .line 1541
    .line 1542
    .line 1543
    if-eq v6, v5, :cond_4e

    .line 1544
    .line 1545
    const v5, 0x656c7374

    .line 1546
    .line 1547
    .line 1548
    if-eq v6, v5, :cond_4e

    .line 1549
    .line 1550
    const v5, 0x73747363

    .line 1551
    .line 1552
    .line 1553
    if-eq v6, v5, :cond_4e

    .line 1554
    .line 1555
    const v5, 0x7374737a

    .line 1556
    .line 1557
    .line 1558
    if-eq v6, v5, :cond_4e

    .line 1559
    .line 1560
    const v5, 0x73747a32

    .line 1561
    .line 1562
    .line 1563
    if-eq v6, v5, :cond_4e

    .line 1564
    .line 1565
    const v5, 0x7374636f

    .line 1566
    .line 1567
    .line 1568
    if-eq v6, v5, :cond_4e

    .line 1569
    .line 1570
    const v5, 0x636f3634

    .line 1571
    .line 1572
    .line 1573
    if-eq v6, v5, :cond_4e

    .line 1574
    .line 1575
    const v5, 0x746b6864

    .line 1576
    .line 1577
    .line 1578
    if-eq v6, v5, :cond_4e

    .line 1579
    .line 1580
    const v5, 0x66747970

    .line 1581
    .line 1582
    .line 1583
    if-eq v6, v5, :cond_4e

    .line 1584
    .line 1585
    const v5, 0x75647461

    .line 1586
    .line 1587
    .line 1588
    if-eq v6, v5, :cond_4e

    .line 1589
    .line 1590
    const v5, 0x6b657973

    .line 1591
    .line 1592
    .line 1593
    if-eq v6, v5, :cond_4e

    .line 1594
    .line 1595
    const v5, 0x696c7374

    .line 1596
    .line 1597
    .line 1598
    if-ne v6, v5, :cond_4f

    .line 1599
    .line 1600
    :cond_4e
    const/16 v5, 0x8

    .line 1601
    .line 1602
    goto :goto_21

    .line 1603
    :cond_4f
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 1604
    .line 1605
    .line 1606
    move-result-wide v3

    .line 1607
    iget v5, v1, Ln0/n;->n:I

    .line 1608
    .line 1609
    int-to-long v5, v5

    .line 1610
    sub-long v31, v3, v5

    .line 1611
    .line 1612
    iget v3, v1, Ln0/n;->l:I

    .line 1613
    .line 1614
    const v4, 0x6d707664

    .line 1615
    .line 1616
    .line 1617
    if-ne v3, v4, :cond_50

    .line 1618
    .line 1619
    new-instance v28, Li0/a;

    .line 1620
    .line 1621
    add-long v35, v31, v5

    .line 1622
    .line 1623
    iget-wide v3, v1, Ln0/n;->m:J

    .line 1624
    .line 1625
    sub-long v37, v3, v5

    .line 1626
    .line 1627
    const-wide/16 v29, 0x0

    .line 1628
    .line 1629
    const-wide v33, -0x7fffffffffffffffL    # -4.9E-324

    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    invoke-direct/range {v28 .. v38}, Li0/a;-><init>(JJJJJ)V

    .line 1635
    .line 1636
    .line 1637
    move-object/from16 v3, v28

    .line 1638
    .line 1639
    iput-object v3, v1, Ln0/n;->F:Li0/a;

    .line 1640
    .line 1641
    :cond_50
    const/4 v13, 0x0

    .line 1642
    iput-object v13, v1, Ln0/n;->o:Lr/o;

    .line 1643
    .line 1644
    const/4 v9, 0x1

    .line 1645
    iput v9, v1, Ln0/n;->k:I

    .line 1646
    .line 1647
    goto/16 :goto_25

    .line 1648
    .line 1649
    :goto_21
    if-ne v3, v5, :cond_51

    .line 1650
    .line 1651
    const/4 v3, 0x1

    .line 1652
    goto :goto_22

    .line 1653
    :cond_51
    const/4 v3, 0x0

    .line 1654
    :goto_22
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 1655
    .line 1656
    .line 1657
    iget-wide v5, v1, Ln0/n;->m:J

    .line 1658
    .line 1659
    const-wide/32 v7, 0x7fffffff

    .line 1660
    .line 1661
    .line 1662
    cmp-long v3, v5, v7

    .line 1663
    .line 1664
    if-gtz v3, :cond_52

    .line 1665
    .line 1666
    const/4 v3, 0x1

    .line 1667
    goto :goto_23

    .line 1668
    :cond_52
    const/4 v3, 0x0

    .line 1669
    :goto_23
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 1670
    .line 1671
    .line 1672
    new-instance v3, Lr/o;

    .line 1673
    .line 1674
    iget-wide v5, v1, Ln0/n;->m:J

    .line 1675
    .line 1676
    long-to-int v5, v5

    .line 1677
    invoke-direct {v3, v5}, Lr/o;-><init>(I)V

    .line 1678
    .line 1679
    .line 1680
    iget-object v4, v4, Lr/o;->a:[B

    .line 1681
    .line 1682
    iget-object v5, v3, Lr/o;->a:[B

    .line 1683
    .line 1684
    const/16 v7, 0x8

    .line 1685
    .line 1686
    const/4 v14, 0x0

    .line 1687
    invoke-static {v4, v14, v5, v14, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1688
    .line 1689
    .line 1690
    iput-object v3, v1, Ln0/n;->o:Lr/o;

    .line 1691
    .line 1692
    const/4 v3, 0x1

    .line 1693
    iput v3, v1, Ln0/n;->k:I

    .line 1694
    .line 1695
    goto :goto_25

    .line 1696
    :goto_24
    invoke-interface {v0}, LT/p;->getPosition()J

    .line 1697
    .line 1698
    .line 1699
    move-result-wide v6

    .line 1700
    iget-wide v11, v1, Ln0/n;->m:J

    .line 1701
    .line 1702
    add-long/2addr v6, v11

    .line 1703
    iget v4, v1, Ln0/n;->n:I

    .line 1704
    .line 1705
    int-to-long v3, v4

    .line 1706
    sub-long/2addr v6, v3

    .line 1707
    cmp-long v3, v11, v3

    .line 1708
    .line 1709
    if-eqz v3, :cond_54

    .line 1710
    .line 1711
    iget v3, v1, Ln0/n;->l:I

    .line 1712
    .line 1713
    if-ne v3, v10, :cond_54

    .line 1714
    .line 1715
    const/16 v3, 0x8

    .line 1716
    .line 1717
    invoke-virtual {v8, v3}, Lr/o;->D(I)V

    .line 1718
    .line 1719
    .line 1720
    iget-object v4, v8, Lr/o;->a:[B

    .line 1721
    .line 1722
    const/4 v14, 0x0

    .line 1723
    invoke-interface {v0, v4, v14, v3}, LT/p;->B([BII)V

    .line 1724
    .line 1725
    .line 1726
    sget-object v3, Ln0/f;->a:[B

    .line 1727
    .line 1728
    iget v3, v8, Lr/o;->b:I

    .line 1729
    .line 1730
    const/4 v13, 0x4

    .line 1731
    invoke-virtual {v8, v13}, Lr/o;->H(I)V

    .line 1732
    .line 1733
    .line 1734
    invoke-virtual {v8}, Lr/o;->h()I

    .line 1735
    .line 1736
    .line 1737
    move-result v4

    .line 1738
    if-eq v4, v9, :cond_53

    .line 1739
    .line 1740
    add-int/lit8 v3, v3, 0x4

    .line 1741
    .line 1742
    :cond_53
    invoke-virtual {v8, v3}, Lr/o;->G(I)V

    .line 1743
    .line 1744
    .line 1745
    iget v3, v8, Lr/o;->b:I

    .line 1746
    .line 1747
    invoke-interface {v0, v3}, LT/p;->q(I)V

    .line 1748
    .line 1749
    .line 1750
    invoke-interface {v0}, LT/p;->o()V

    .line 1751
    .line 1752
    .line 1753
    :cond_54
    new-instance v3, Ls/b;

    .line 1754
    .line 1755
    iget v4, v1, Ln0/n;->l:I

    .line 1756
    .line 1757
    invoke-direct {v3, v6, v7, v4}, Ls/b;-><init>(JI)V

    .line 1758
    .line 1759
    .line 1760
    invoke-virtual {v5, v3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 1761
    .line 1762
    .line 1763
    iget-wide v3, v1, Ln0/n;->m:J

    .line 1764
    .line 1765
    iget v5, v1, Ln0/n;->n:I

    .line 1766
    .line 1767
    int-to-long v8, v5

    .line 1768
    cmp-long v3, v3, v8

    .line 1769
    .line 1770
    if-nez v3, :cond_55

    .line 1771
    .line 1772
    invoke-virtual {v1, v6, v7}, Ln0/n;->l(J)V

    .line 1773
    .line 1774
    .line 1775
    goto :goto_25

    .line 1776
    :cond_55
    const/4 v14, 0x0

    .line 1777
    iput v14, v1, Ln0/n;->k:I

    .line 1778
    .line 1779
    iput v14, v1, Ln0/n;->n:I

    .line 1780
    .line 1781
    :goto_25
    const/4 v9, 0x1

    .line 1782
    :goto_26
    if-nez v9, :cond_0

    .line 1783
    .line 1784
    const/16 v23, -0x1

    .line 1785
    .line 1786
    :goto_27
    return v23

    .line 1787
    :cond_56
    const-string v0, "Atom size less than header length (unsupported)."

    .line 1788
    .line 1789
    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v0

    .line 1793
    throw v0

    .line 1794
    nop

    .line 1795
    :sswitch_data_0
    .sparse-switch
        -0x6604662e -> :sswitch_4
        -0x4f6659e5 -> :sswitch_3
        -0x4a96a712 -> :sswitch_2
        -0x3182f331 -> :sswitch_1
        0x68f2d704 -> :sswitch_0
    .end sparse-switch

    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final k()J
    .locals 2

    .line 1
    iget-wide v0, p0, Ln0/n;->D:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final l(J)V
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    :cond_0
    :goto_0
    iget-object v0, v1, Ln0/n;->g:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v2, :cond_71

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ls/b;

    .line 17
    .line 18
    iget-wide v5, v2, Ls/b;->l:J

    .line 19
    .line 20
    cmp-long v2, v5, p1

    .line 21
    .line 22
    if-nez v2, :cond_71

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    move-object v5, v2

    .line 29
    check-cast v5, Ls/b;

    .line 30
    .line 31
    iget v2, v5, Ls/d;->k:I

    .line 32
    .line 33
    const v6, 0x6d6f6f76

    .line 34
    .line 35
    .line 36
    if-ne v2, v6, :cond_70

    .line 37
    .line 38
    const v2, 0x6d657461

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v2}, Ls/b;->h(I)Ls/b;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    new-instance v7, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    const/4 v13, 0x1

    .line 51
    const v8, 0x68646c72    # 4.3148E24f

    .line 52
    .line 53
    .line 54
    const/4 v9, 0x4

    .line 55
    const/16 v10, 0x10

    .line 56
    .line 57
    const v11, 0x64617461

    .line 58
    .line 59
    .line 60
    const/16 v12, 0xc

    .line 61
    .line 62
    const v15, 0x696c7374

    .line 63
    .line 64
    .line 65
    const-wide/16 v16, 0x0

    .line 66
    .line 67
    move-object/from16 v18, v7

    .line 68
    .line 69
    iget v7, v1, Ln0/n;->b:I

    .line 70
    .line 71
    const/16 v2, 0x8

    .line 72
    .line 73
    move/from16 v20, v7

    .line 74
    .line 75
    if-eqz v6, :cond_13

    .line 76
    .line 77
    sget-object v21, Ln0/f;->a:[B

    .line 78
    .line 79
    invoke-virtual {v6, v8}, Ls/b;->i(I)Ls/c;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    const v8, 0x6b657973

    .line 84
    .line 85
    .line 86
    invoke-virtual {v6, v8}, Ls/b;->i(I)Ls/c;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v6, v15}, Ls/b;->i(I)Ls/c;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    if-eqz v7, :cond_8

    .line 95
    .line 96
    if-eqz v8, :cond_8

    .line 97
    .line 98
    if-eqz v6, :cond_8

    .line 99
    .line 100
    iget-object v7, v7, Ls/c;->l:Lr/o;

    .line 101
    .line 102
    invoke-virtual {v7, v10}, Lr/o;->G(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7}, Lr/o;->h()I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    const v10, 0x6d647461

    .line 110
    .line 111
    .line 112
    if-eq v7, v10, :cond_1

    .line 113
    .line 114
    goto/16 :goto_6

    .line 115
    .line 116
    :cond_1
    iget-object v7, v8, Ls/c;->l:Lr/o;

    .line 117
    .line 118
    invoke-virtual {v7, v12}, Lr/o;->G(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7}, Lr/o;->h()I

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    new-array v10, v8, [Ljava/lang/String;

    .line 126
    .line 127
    move v12, v3

    .line 128
    :goto_1
    if-ge v12, v8, :cond_2

    .line 129
    .line 130
    invoke-virtual {v7}, Lr/o;->h()I

    .line 131
    .line 132
    .line 133
    move-result v25

    .line 134
    invoke-virtual {v7, v9}, Lr/o;->H(I)V

    .line 135
    .line 136
    .line 137
    add-int/lit8 v15, v25, -0x8

    .line 138
    .line 139
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 140
    .line 141
    invoke-virtual {v7, v15, v9}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    aput-object v9, v10, v12

    .line 146
    .line 147
    add-int/lit8 v12, v12, 0x1

    .line 148
    .line 149
    const/4 v9, 0x4

    .line 150
    const v15, 0x696c7374

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_2
    iget-object v6, v6, Ls/c;->l:Lr/o;

    .line 155
    .line 156
    invoke-virtual {v6, v2}, Lr/o;->G(I)V

    .line 157
    .line 158
    .line 159
    new-instance v7, Ljava/util/ArrayList;

    .line 160
    .line 161
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 162
    .line 163
    .line 164
    :goto_2
    invoke-virtual {v6}, Lr/o;->a()I

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    if-le v9, v2, :cond_7

    .line 169
    .line 170
    iget v9, v6, Lr/o;->b:I

    .line 171
    .line 172
    invoke-virtual {v6}, Lr/o;->h()I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    invoke-virtual {v6}, Lr/o;->h()I

    .line 177
    .line 178
    .line 179
    move-result v15

    .line 180
    sub-int/2addr v15, v13

    .line 181
    if-ltz v15, :cond_5

    .line 182
    .line 183
    if-ge v15, v8, :cond_5

    .line 184
    .line 185
    aget-object v15, v10, v15

    .line 186
    .line 187
    add-int v2, v9, v12

    .line 188
    .line 189
    :goto_3
    iget v14, v6, Lr/o;->b:I

    .line 190
    .line 191
    if-ge v14, v2, :cond_4

    .line 192
    .line 193
    invoke-virtual {v6}, Lr/o;->h()I

    .line 194
    .line 195
    .line 196
    move-result v28

    .line 197
    invoke-virtual {v6}, Lr/o;->h()I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-ne v4, v11, :cond_3

    .line 202
    .line 203
    invoke-virtual {v6}, Lr/o;->h()I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    invoke-virtual {v6}, Lr/o;->h()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    add-int/lit8 v14, v28, -0x10

    .line 212
    .line 213
    new-array v11, v14, [B

    .line 214
    .line 215
    invoke-virtual {v6, v11, v3, v14}, Lr/o;->f([BII)V

    .line 216
    .line 217
    .line 218
    new-instance v14, Ls/a;

    .line 219
    .line 220
    invoke-direct {v14, v15, v11, v4, v2}, Ls/a;-><init>(Ljava/lang/String;[BII)V

    .line 221
    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_3
    add-int v14, v14, v28

    .line 225
    .line 226
    invoke-virtual {v6, v14}, Lr/o;->G(I)V

    .line 227
    .line 228
    .line 229
    const v11, 0x64617461

    .line 230
    .line 231
    .line 232
    goto :goto_3

    .line 233
    :cond_4
    const/4 v14, 0x0

    .line 234
    :goto_4
    if-eqz v14, :cond_6

    .line 235
    .line 236
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_5
    const-string v2, "BoxParsers"

    .line 241
    .line 242
    const-string v4, "Skipped metadata with unknown key index: "

    .line 243
    .line 244
    invoke-static {v15, v4, v2}, LB/z;->k(ILjava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_6
    :goto_5
    add-int/2addr v9, v12

    .line 248
    invoke-virtual {v6, v9}, Lr/o;->G(I)V

    .line 249
    .line 250
    .line 251
    const/16 v2, 0x8

    .line 252
    .line 253
    const v11, 0x64617461

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_7
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_9

    .line 262
    .line 263
    :cond_8
    :goto_6
    const/4 v2, 0x0

    .line 264
    goto :goto_7

    .line 265
    :cond_9
    new-instance v2, Lo/B;

    .line 266
    .line 267
    invoke-direct {v2, v7}, Lo/B;-><init>(Ljava/util/List;)V

    .line 268
    .line 269
    .line 270
    :goto_7
    iget-boolean v4, v1, Ln0/n;->x:Z

    .line 271
    .line 272
    if-eqz v4, :cond_10

    .line 273
    .line 274
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    const-string v4, "editable.tracks.samples.location"

    .line 278
    .line 279
    invoke-static {v2, v4}, Ln0/q;->b(Lo/B;Ljava/lang/String;)Ls/a;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    if-eqz v4, :cond_a

    .line 284
    .line 285
    iget-object v4, v4, Ls/a;->k:[B

    .line 286
    .line 287
    aget-byte v4, v4, v3

    .line 288
    .line 289
    if-nez v4, :cond_a

    .line 290
    .line 291
    iget-wide v6, v1, Ln0/n;->w:J

    .line 292
    .line 293
    const-wide/16 v8, 0x10

    .line 294
    .line 295
    add-long/2addr v6, v8

    .line 296
    iput-wide v6, v1, Ln0/n;->y:J

    .line 297
    .line 298
    :cond_a
    const-string v4, "editable.tracks.map"

    .line 299
    .line 300
    invoke-static {v2, v4}, Ln0/q;->b(Lo/B;Ljava/lang/String;)Ls/a;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    invoke-static {v4}, Lr/k;->h(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v4}, Ls/a;->d()Ljava/util/ArrayList;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    new-instance v7, Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 314
    .line 315
    .line 316
    move-result v6

    .line 317
    invoke-direct {v7, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 318
    .line 319
    .line 320
    move v6, v3

    .line 321
    :goto_8
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 322
    .line 323
    .line 324
    move-result v8

    .line 325
    if-ge v6, v8, :cond_f

    .line 326
    .line 327
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v8

    .line 331
    check-cast v8, Ljava/lang/Integer;

    .line 332
    .line 333
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 334
    .line 335
    .line 336
    move-result v8

    .line 337
    if-eqz v8, :cond_e

    .line 338
    .line 339
    if-eq v8, v13, :cond_d

    .line 340
    .line 341
    const/4 v9, 0x2

    .line 342
    if-eq v8, v9, :cond_c

    .line 343
    .line 344
    const/4 v9, 0x3

    .line 345
    if-eq v8, v9, :cond_b

    .line 346
    .line 347
    move v8, v3

    .line 348
    goto :goto_9

    .line 349
    :cond_b
    const/4 v8, 0x4

    .line 350
    goto :goto_9

    .line 351
    :cond_c
    const/4 v8, 0x3

    .line 352
    goto :goto_9

    .line 353
    :cond_d
    const/4 v8, 0x2

    .line 354
    goto :goto_9

    .line 355
    :cond_e
    move v8, v13

    .line 356
    :goto_9
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 357
    .line 358
    .line 359
    move-result-object v8

    .line 360
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    add-int/lit8 v6, v6, 0x1

    .line 364
    .line 365
    goto :goto_8

    .line 366
    :cond_f
    move-object v4, v7

    .line 367
    goto :goto_b

    .line 368
    :cond_10
    if-nez v2, :cond_11

    .line 369
    .line 370
    goto :goto_a

    .line 371
    :cond_11
    and-int/lit8 v4, v20, 0x40

    .line 372
    .line 373
    if-eqz v4, :cond_12

    .line 374
    .line 375
    const-string v4, "editable.tracks.offset"

    .line 376
    .line 377
    invoke-static {v2, v4}, Ln0/q;->b(Lo/B;Ljava/lang/String;)Ls/a;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    if-eqz v4, :cond_12

    .line 382
    .line 383
    new-instance v6, Lr/o;

    .line 384
    .line 385
    iget-object v4, v4, Ls/a;->k:[B

    .line 386
    .line 387
    invoke-direct {v6, v4}, Lr/o;-><init>([B)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v6}, Lr/o;->z()J

    .line 391
    .line 392
    .line 393
    move-result-wide v6

    .line 394
    cmp-long v4, v6, v16

    .line 395
    .line 396
    if-lez v4, :cond_12

    .line 397
    .line 398
    iput-wide v6, v1, Ln0/n;->w:J

    .line 399
    .line 400
    iput-boolean v13, v1, Ln0/n;->v:Z

    .line 401
    .line 402
    move-object/from16 v32, v0

    .line 403
    .line 404
    goto/16 :goto_3d

    .line 405
    .line 406
    :cond_12
    :goto_a
    move-object/from16 v4, v18

    .line 407
    .line 408
    goto :goto_b

    .line 409
    :cond_13
    move-object/from16 v4, v18

    .line 410
    .line 411
    const/4 v2, 0x0

    .line 412
    :goto_b
    new-instance v14, Ljava/util/ArrayList;

    .line 413
    .line 414
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 415
    .line 416
    .line 417
    iget v6, v1, Ln0/n;->E:I

    .line 418
    .line 419
    if-ne v6, v13, :cond_14

    .line 420
    .line 421
    move v11, v13

    .line 422
    goto :goto_c

    .line 423
    :cond_14
    move v11, v3

    .line 424
    :goto_c
    new-instance v6, LT/w;

    .line 425
    .line 426
    invoke-direct {v6}, LT/w;-><init>()V

    .line 427
    .line 428
    .line 429
    const v7, 0x75647461

    .line 430
    .line 431
    .line 432
    invoke-virtual {v5, v7}, Ls/b;->i(I)Ls/c;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    if-eqz v7, :cond_53

    .line 437
    .line 438
    sget-object v9, Ln0/f;->a:[B

    .line 439
    .line 440
    iget-object v7, v7, Ls/c;->l:Lr/o;

    .line 441
    .line 442
    const/16 v9, 0x8

    .line 443
    .line 444
    invoke-virtual {v7, v9}, Lr/o;->G(I)V

    .line 445
    .line 446
    .line 447
    new-instance v10, Lo/B;

    .line 448
    .line 449
    new-array v12, v3, [Lo/A;

    .line 450
    .line 451
    invoke-direct {v10, v12}, Lo/B;-><init>([Lo/A;)V

    .line 452
    .line 453
    .line 454
    :goto_d
    invoke-virtual {v7}, Lr/o;->a()I

    .line 455
    .line 456
    .line 457
    move-result v12

    .line 458
    if-lt v12, v9, :cond_52

    .line 459
    .line 460
    iget v12, v7, Lr/o;->b:I

    .line 461
    .line 462
    invoke-virtual {v7}, Lr/o;->h()I

    .line 463
    .line 464
    .line 465
    move-result v18

    .line 466
    invoke-virtual {v7}, Lr/o;->h()I

    .line 467
    .line 468
    .line 469
    move-result v8

    .line 470
    const v15, 0x6d657461

    .line 471
    .line 472
    .line 473
    if-ne v8, v15, :cond_41

    .line 474
    .line 475
    invoke-virtual {v7, v12}, Lr/o;->G(I)V

    .line 476
    .line 477
    .line 478
    add-int v8, v12, v18

    .line 479
    .line 480
    invoke-virtual {v7, v9}, Lr/o;->H(I)V

    .line 481
    .line 482
    .line 483
    iget v9, v7, Lr/o;->b:I

    .line 484
    .line 485
    const/4 v15, 0x4

    .line 486
    invoke-virtual {v7, v15}, Lr/o;->H(I)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v7}, Lr/o;->h()I

    .line 490
    .line 491
    .line 492
    move-result v15

    .line 493
    const v3, 0x68646c72    # 4.3148E24f

    .line 494
    .line 495
    .line 496
    if-eq v15, v3, :cond_15

    .line 497
    .line 498
    add-int/lit8 v9, v9, 0x4

    .line 499
    .line 500
    :cond_15
    invoke-virtual {v7, v9}, Lr/o;->G(I)V

    .line 501
    .line 502
    .line 503
    :goto_e
    iget v9, v7, Lr/o;->b:I

    .line 504
    .line 505
    if-ge v9, v8, :cond_40

    .line 506
    .line 507
    invoke-virtual {v7}, Lr/o;->h()I

    .line 508
    .line 509
    .line 510
    move-result v15

    .line 511
    invoke-virtual {v7}, Lr/o;->h()I

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    move/from16 v31, v13

    .line 516
    .line 517
    const v13, 0x696c7374

    .line 518
    .line 519
    .line 520
    if-ne v3, v13, :cond_3f

    .line 521
    .line 522
    invoke-virtual {v7, v9}, Lr/o;->G(I)V

    .line 523
    .line 524
    .line 525
    add-int/2addr v9, v15

    .line 526
    const/16 v3, 0x8

    .line 527
    .line 528
    invoke-virtual {v7, v3}, Lr/o;->H(I)V

    .line 529
    .line 530
    .line 531
    new-instance v3, Ljava/util/ArrayList;

    .line 532
    .line 533
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 534
    .line 535
    .line 536
    :goto_f
    iget v8, v7, Lr/o;->b:I

    .line 537
    .line 538
    if-ge v8, v9, :cond_3d

    .line 539
    .line 540
    const-string v15, "Skipped unknown metadata entry: "

    .line 541
    .line 542
    invoke-virtual {v7}, Lr/o;->h()I

    .line 543
    .line 544
    .line 545
    move-result v26

    .line 546
    add-int v8, v26, v8

    .line 547
    .line 548
    invoke-virtual {v7}, Lr/o;->h()I

    .line 549
    .line 550
    .line 551
    move-result v13

    .line 552
    move-object/from16 v32, v0

    .line 553
    .line 554
    shr-int/lit8 v0, v13, 0x18

    .line 555
    .line 556
    and-int/lit16 v0, v0, 0xff

    .line 557
    .line 558
    move/from16 v33, v9

    .line 559
    .line 560
    const/16 v9, 0xa9

    .line 561
    .line 562
    move/from16 v34, v11

    .line 563
    .line 564
    const-string v11, "MetadataUtil"

    .line 565
    .line 566
    move-object/from16 v35, v14

    .line 567
    .line 568
    const-string v14, "TCON"

    .line 569
    .line 570
    if-eq v0, v9, :cond_16

    .line 571
    .line 572
    const/16 v9, 0xfd

    .line 573
    .line 574
    if-ne v0, v9, :cond_17

    .line 575
    .line 576
    :cond_16
    const/16 v21, 0x0

    .line 577
    .line 578
    const v29, 0x64617461

    .line 579
    .line 580
    .line 581
    goto/16 :goto_17

    .line 582
    .line 583
    :cond_17
    const v0, 0x676e7265

    .line 584
    .line 585
    .line 586
    if-ne v13, v0, :cond_19

    .line 587
    .line 588
    :try_start_0
    invoke-static {v7}, Ln0/q;->g(Lr/o;)I

    .line 589
    .line 590
    .line 591
    move-result v0

    .line 592
    add-int/lit8 v0, v0, -0x1

    .line 593
    .line 594
    invoke-static {v0}, Lh0/j;->a(I)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    if-eqz v0, :cond_18

    .line 599
    .line 600
    new-instance v9, Lh0/n;

    .line 601
    .line 602
    invoke-static {v0}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    const/4 v13, 0x0

    .line 607
    invoke-direct {v9, v14, v13, v0}, Lh0/n;-><init>(Ljava/lang/String;Ljava/lang/String;LS0/Z;)V

    .line 608
    .line 609
    .line 610
    goto :goto_10

    .line 611
    :cond_18
    const/4 v13, 0x0

    .line 612
    const-string v0, "Failed to parse standard genre code"

    .line 613
    .line 614
    invoke-static {v11, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 615
    .line 616
    .line 617
    move-object v9, v13

    .line 618
    :goto_10
    invoke-virtual {v7, v8}, Lr/o;->G(I)V

    .line 619
    .line 620
    .line 621
    move-object/from16 v21, v13

    .line 622
    .line 623
    const v29, 0x64617461

    .line 624
    .line 625
    .line 626
    move-object v13, v9

    .line 627
    goto/16 :goto_1c

    .line 628
    .line 629
    :cond_19
    const/16 v21, 0x0

    .line 630
    .line 631
    const v0, 0x6469736b

    .line 632
    .line 633
    .line 634
    if-ne v13, v0, :cond_1a

    .line 635
    .line 636
    :try_start_1
    const-string v0, "TPOS"

    .line 637
    .line 638
    invoke-static {v13, v0, v7}, Ln0/q;->f(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 639
    .line 640
    .line 641
    move-result-object v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 642
    :goto_11
    invoke-virtual {v7, v8}, Lr/o;->G(I)V

    .line 643
    .line 644
    .line 645
    const v29, 0x64617461

    .line 646
    .line 647
    .line 648
    goto/16 :goto_1c

    .line 649
    .line 650
    :catchall_0
    move-exception v0

    .line 651
    goto/16 :goto_1d

    .line 652
    .line 653
    :cond_1a
    const v0, 0x74726b6e

    .line 654
    .line 655
    .line 656
    if-ne v13, v0, :cond_1b

    .line 657
    .line 658
    :try_start_2
    const-string v0, "TRCK"

    .line 659
    .line 660
    invoke-static {v13, v0, v7}, Ln0/q;->f(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 661
    .line 662
    .line 663
    move-result-object v13

    .line 664
    goto :goto_11

    .line 665
    :cond_1b
    const v0, 0x746d706f

    .line 666
    .line 667
    .line 668
    if-ne v13, v0, :cond_1c

    .line 669
    .line 670
    const-string v0, "TBPM"

    .line 671
    .line 672
    move/from16 v9, v31

    .line 673
    .line 674
    const/4 v11, 0x0

    .line 675
    invoke-static {v13, v0, v7, v9, v11}, Ln0/q;->h(ILjava/lang/String;Lr/o;ZZ)Lh0/i;

    .line 676
    .line 677
    .line 678
    move-result-object v13

    .line 679
    goto :goto_11

    .line 680
    :cond_1c
    const v0, 0x6370696c

    .line 681
    .line 682
    .line 683
    if-ne v13, v0, :cond_1d

    .line 684
    .line 685
    const-string v0, "TCMP"

    .line 686
    .line 687
    const/4 v9, 0x1

    .line 688
    invoke-static {v13, v0, v7, v9, v9}, Ln0/q;->h(ILjava/lang/String;Lr/o;ZZ)Lh0/i;

    .line 689
    .line 690
    .line 691
    move-result-object v13

    .line 692
    goto :goto_11

    .line 693
    :cond_1d
    const v0, 0x636f7672

    .line 694
    .line 695
    .line 696
    if-ne v13, v0, :cond_1e

    .line 697
    .line 698
    invoke-static {v7}, Ln0/q;->e(Lr/o;)Lh0/a;

    .line 699
    .line 700
    .line 701
    move-result-object v13

    .line 702
    goto :goto_11

    .line 703
    :cond_1e
    const v0, 0x61415254

    .line 704
    .line 705
    .line 706
    if-ne v13, v0, :cond_1f

    .line 707
    .line 708
    const-string v0, "TPE2"

    .line 709
    .line 710
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 711
    .line 712
    .line 713
    move-result-object v13

    .line 714
    goto :goto_11

    .line 715
    :cond_1f
    const v0, 0x736f6e6d

    .line 716
    .line 717
    .line 718
    if-ne v13, v0, :cond_20

    .line 719
    .line 720
    const-string v0, "TSOT"

    .line 721
    .line 722
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 723
    .line 724
    .line 725
    move-result-object v13

    .line 726
    goto :goto_11

    .line 727
    :cond_20
    const v0, 0x736f616c

    .line 728
    .line 729
    .line 730
    if-ne v13, v0, :cond_21

    .line 731
    .line 732
    const-string v0, "TSOA"

    .line 733
    .line 734
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 735
    .line 736
    .line 737
    move-result-object v13

    .line 738
    goto :goto_11

    .line 739
    :cond_21
    const v0, 0x736f6172

    .line 740
    .line 741
    .line 742
    if-ne v13, v0, :cond_22

    .line 743
    .line 744
    const-string v0, "TSOP"

    .line 745
    .line 746
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 747
    .line 748
    .line 749
    move-result-object v13

    .line 750
    goto :goto_11

    .line 751
    :cond_22
    const v0, 0x736f6161

    .line 752
    .line 753
    .line 754
    if-ne v13, v0, :cond_23

    .line 755
    .line 756
    const-string v0, "TSO2"

    .line 757
    .line 758
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 759
    .line 760
    .line 761
    move-result-object v13

    .line 762
    goto :goto_11

    .line 763
    :cond_23
    const v0, 0x736f636f

    .line 764
    .line 765
    .line 766
    if-ne v13, v0, :cond_24

    .line 767
    .line 768
    const-string v0, "TSOC"

    .line 769
    .line 770
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 771
    .line 772
    .line 773
    move-result-object v13

    .line 774
    goto/16 :goto_11

    .line 775
    .line 776
    :cond_24
    const v0, 0x72746e67

    .line 777
    .line 778
    .line 779
    if-ne v13, v0, :cond_25

    .line 780
    .line 781
    const-string v0, "ITUNESADVISORY"

    .line 782
    .line 783
    const/4 v11, 0x0

    .line 784
    invoke-static {v13, v0, v7, v11, v11}, Ln0/q;->h(ILjava/lang/String;Lr/o;ZZ)Lh0/i;

    .line 785
    .line 786
    .line 787
    move-result-object v13

    .line 788
    goto/16 :goto_11

    .line 789
    .line 790
    :cond_25
    const v0, 0x70676170

    .line 791
    .line 792
    .line 793
    if-ne v13, v0, :cond_26

    .line 794
    .line 795
    const-string v0, "ITUNESGAPLESS"

    .line 796
    .line 797
    const/4 v9, 0x1

    .line 798
    const/4 v11, 0x0

    .line 799
    invoke-static {v13, v0, v7, v11, v9}, Ln0/q;->h(ILjava/lang/String;Lr/o;ZZ)Lh0/i;

    .line 800
    .line 801
    .line 802
    move-result-object v13

    .line 803
    goto/16 :goto_11

    .line 804
    .line 805
    :cond_26
    const v0, 0x736f736e

    .line 806
    .line 807
    .line 808
    if-ne v13, v0, :cond_27

    .line 809
    .line 810
    const-string v0, "TVSHOWSORT"

    .line 811
    .line 812
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 813
    .line 814
    .line 815
    move-result-object v13

    .line 816
    goto/16 :goto_11

    .line 817
    .line 818
    :cond_27
    const v0, 0x74767368

    .line 819
    .line 820
    .line 821
    if-ne v13, v0, :cond_28

    .line 822
    .line 823
    const-string v0, "TVSHOW"

    .line 824
    .line 825
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 826
    .line 827
    .line 828
    move-result-object v13

    .line 829
    goto/16 :goto_11

    .line 830
    .line 831
    :cond_28
    const v0, 0x2d2d2d2d

    .line 832
    .line 833
    .line 834
    if-ne v13, v0, :cond_2f

    .line 835
    .line 836
    move-object/from16 v0, v21

    .line 837
    .line 838
    move-object v13, v0

    .line 839
    const/4 v9, -0x1

    .line 840
    const/4 v11, -0x1

    .line 841
    :goto_12
    iget v14, v7, Lr/o;->b:I

    .line 842
    .line 843
    if-ge v14, v8, :cond_2c

    .line 844
    .line 845
    invoke-virtual {v7}, Lr/o;->h()I

    .line 846
    .line 847
    .line 848
    move-result v15

    .line 849
    move/from16 v36, v11

    .line 850
    .line 851
    invoke-virtual {v7}, Lr/o;->h()I

    .line 852
    .line 853
    .line 854
    move-result v11

    .line 855
    move/from16 v37, v14

    .line 856
    .line 857
    const/4 v14, 0x4

    .line 858
    invoke-virtual {v7, v14}, Lr/o;->H(I)V

    .line 859
    .line 860
    .line 861
    const v14, 0x6d65616e

    .line 862
    .line 863
    .line 864
    if-ne v11, v14, :cond_29

    .line 865
    .line 866
    add-int/lit8 v15, v15, -0xc

    .line 867
    .line 868
    invoke-virtual {v7, v15}, Lr/o;->q(I)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v11

    .line 872
    move-object v13, v11

    .line 873
    :goto_13
    move/from16 v11, v36

    .line 874
    .line 875
    const v14, 0x64617461

    .line 876
    .line 877
    .line 878
    goto :goto_12

    .line 879
    :cond_29
    const v14, 0x6e616d65

    .line 880
    .line 881
    .line 882
    if-ne v11, v14, :cond_2a

    .line 883
    .line 884
    add-int/lit8 v15, v15, -0xc

    .line 885
    .line 886
    invoke-virtual {v7, v15}, Lr/o;->q(I)Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    goto :goto_13

    .line 891
    :cond_2a
    const v14, 0x64617461

    .line 892
    .line 893
    .line 894
    if-ne v11, v14, :cond_2b

    .line 895
    .line 896
    move v11, v15

    .line 897
    move/from16 v9, v37

    .line 898
    .line 899
    goto :goto_14

    .line 900
    :cond_2b
    move/from16 v11, v36

    .line 901
    .line 902
    :goto_14
    add-int/lit8 v15, v15, -0xc

    .line 903
    .line 904
    invoke-virtual {v7, v15}, Lr/o;->H(I)V

    .line 905
    .line 906
    .line 907
    goto :goto_12

    .line 908
    :cond_2c
    move/from16 v36, v11

    .line 909
    .line 910
    const v14, 0x64617461

    .line 911
    .line 912
    .line 913
    if-eqz v13, :cond_2e

    .line 914
    .line 915
    if-eqz v0, :cond_2e

    .line 916
    .line 917
    const/4 v11, -0x1

    .line 918
    if-ne v9, v11, :cond_2d

    .line 919
    .line 920
    goto :goto_15

    .line 921
    :cond_2d
    invoke-virtual {v7, v9}, Lr/o;->G(I)V

    .line 922
    .line 923
    .line 924
    const/16 v9, 0x10

    .line 925
    .line 926
    invoke-virtual {v7, v9}, Lr/o;->H(I)V

    .line 927
    .line 928
    .line 929
    add-int/lit8 v11, v36, -0x10

    .line 930
    .line 931
    invoke-virtual {v7, v11}, Lr/o;->q(I)Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v9

    .line 935
    new-instance v11, Lh0/k;

    .line 936
    .line 937
    invoke-direct {v11, v13, v0, v9}, Lh0/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 938
    .line 939
    .line 940
    move-object v13, v11

    .line 941
    goto :goto_16

    .line 942
    :cond_2e
    :goto_15
    move-object/from16 v13, v21

    .line 943
    .line 944
    :goto_16
    invoke-virtual {v7, v8}, Lr/o;->G(I)V

    .line 945
    .line 946
    .line 947
    move/from16 v29, v14

    .line 948
    .line 949
    goto/16 :goto_1c

    .line 950
    .line 951
    :cond_2f
    const v29, 0x64617461

    .line 952
    .line 953
    .line 954
    goto/16 :goto_19

    .line 955
    .line 956
    :goto_17
    const v0, 0xffffff

    .line 957
    .line 958
    .line 959
    and-int/2addr v0, v13

    .line 960
    const v9, 0x636d74

    .line 961
    .line 962
    .line 963
    if-ne v0, v9, :cond_30

    .line 964
    .line 965
    :try_start_3
    invoke-static {v13, v7}, Ln0/q;->d(ILr/o;)Lh0/e;

    .line 966
    .line 967
    .line 968
    move-result-object v13
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 969
    :goto_18
    invoke-virtual {v7, v8}, Lr/o;->G(I)V

    .line 970
    .line 971
    .line 972
    goto/16 :goto_1c

    .line 973
    .line 974
    :cond_30
    const v9, 0x6e616d

    .line 975
    .line 976
    .line 977
    if-eq v0, v9, :cond_3b

    .line 978
    .line 979
    const v9, 0x74726b

    .line 980
    .line 981
    .line 982
    if-ne v0, v9, :cond_31

    .line 983
    .line 984
    goto/16 :goto_1b

    .line 985
    .line 986
    :cond_31
    const v9, 0x636f6d

    .line 987
    .line 988
    .line 989
    if-eq v0, v9, :cond_3a

    .line 990
    .line 991
    const v9, 0x777274

    .line 992
    .line 993
    .line 994
    if-ne v0, v9, :cond_32

    .line 995
    .line 996
    goto/16 :goto_1a

    .line 997
    .line 998
    :cond_32
    const v9, 0x646179

    .line 999
    .line 1000
    .line 1001
    if-ne v0, v9, :cond_33

    .line 1002
    .line 1003
    :try_start_4
    const-string v0, "TDRC"

    .line 1004
    .line 1005
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v13

    .line 1009
    goto :goto_18

    .line 1010
    :cond_33
    const v9, 0x415254

    .line 1011
    .line 1012
    .line 1013
    if-ne v0, v9, :cond_34

    .line 1014
    .line 1015
    const-string v0, "TPE1"

    .line 1016
    .line 1017
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v13

    .line 1021
    goto :goto_18

    .line 1022
    :cond_34
    const v9, 0x746f6f

    .line 1023
    .line 1024
    .line 1025
    if-ne v0, v9, :cond_35

    .line 1026
    .line 1027
    const-string v0, "TSSE"

    .line 1028
    .line 1029
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v13

    .line 1033
    goto :goto_18

    .line 1034
    :cond_35
    const v9, 0x616c62

    .line 1035
    .line 1036
    .line 1037
    if-ne v0, v9, :cond_36

    .line 1038
    .line 1039
    const-string v0, "TALB"

    .line 1040
    .line 1041
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v13

    .line 1045
    goto :goto_18

    .line 1046
    :cond_36
    const v9, 0x6c7972

    .line 1047
    .line 1048
    .line 1049
    if-ne v0, v9, :cond_37

    .line 1050
    .line 1051
    const-string v0, "USLT"

    .line 1052
    .line 1053
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v13

    .line 1057
    goto :goto_18

    .line 1058
    :cond_37
    const v9, 0x67656e

    .line 1059
    .line 1060
    .line 1061
    if-ne v0, v9, :cond_38

    .line 1062
    .line 1063
    invoke-static {v13, v14, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v13

    .line 1067
    goto :goto_18

    .line 1068
    :cond_38
    const v9, 0x677270

    .line 1069
    .line 1070
    .line 1071
    if-ne v0, v9, :cond_39

    .line 1072
    .line 1073
    const-string v0, "TIT1"

    .line 1074
    .line 1075
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v13

    .line 1079
    goto :goto_18

    .line 1080
    :cond_39
    :goto_19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1081
    .line 1082
    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1083
    .line 1084
    .line 1085
    invoke-static {v13}, Ls/d;->c(I)Ljava/lang/String;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v9

    .line 1089
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1090
    .line 1091
    .line 1092
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v0

    .line 1096
    invoke-static {v11, v0}, Lr/k;->j(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v7, v8}, Lr/o;->G(I)V

    .line 1100
    .line 1101
    .line 1102
    move-object/from16 v13, v21

    .line 1103
    .line 1104
    goto :goto_1c

    .line 1105
    :cond_3a
    :goto_1a
    :try_start_5
    const-string v0, "TCOM"

    .line 1106
    .line 1107
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v13

    .line 1111
    goto/16 :goto_18

    .line 1112
    .line 1113
    :cond_3b
    :goto_1b
    const-string v0, "TIT2"

    .line 1114
    .line 1115
    invoke-static {v13, v0, v7}, Ln0/q;->j(ILjava/lang/String;Lr/o;)Lh0/n;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 1119
    goto/16 :goto_18

    .line 1120
    .line 1121
    :goto_1c
    if-eqz v13, :cond_3c

    .line 1122
    .line 1123
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1124
    .line 1125
    .line 1126
    :cond_3c
    move-object/from16 v0, v32

    .line 1127
    .line 1128
    move/from16 v9, v33

    .line 1129
    .line 1130
    move/from16 v11, v34

    .line 1131
    .line 1132
    move-object/from16 v14, v35

    .line 1133
    .line 1134
    const v13, 0x696c7374

    .line 1135
    .line 1136
    .line 1137
    const/16 v31, 0x1

    .line 1138
    .line 1139
    goto/16 :goto_f

    .line 1140
    .line 1141
    :goto_1d
    invoke-virtual {v7, v8}, Lr/o;->G(I)V

    .line 1142
    .line 1143
    .line 1144
    throw v0

    .line 1145
    :cond_3d
    move-object/from16 v32, v0

    .line 1146
    .line 1147
    move/from16 v34, v11

    .line 1148
    .line 1149
    move-object/from16 v35, v14

    .line 1150
    .line 1151
    const/16 v21, 0x0

    .line 1152
    .line 1153
    const v29, 0x64617461

    .line 1154
    .line 1155
    .line 1156
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1157
    .line 1158
    .line 1159
    move-result v0

    .line 1160
    if-eqz v0, :cond_3e

    .line 1161
    .line 1162
    :goto_1e
    move-object/from16 v13, v21

    .line 1163
    .line 1164
    goto :goto_1f

    .line 1165
    :cond_3e
    new-instance v13, Lo/B;

    .line 1166
    .line 1167
    invoke-direct {v13, v3}, Lo/B;-><init>(Ljava/util/List;)V

    .line 1168
    .line 1169
    .line 1170
    goto :goto_1f

    .line 1171
    :cond_3f
    move-object/from16 v32, v0

    .line 1172
    .line 1173
    move/from16 v34, v11

    .line 1174
    .line 1175
    move-object/from16 v35, v14

    .line 1176
    .line 1177
    const/16 v21, 0x0

    .line 1178
    .line 1179
    const v29, 0x64617461

    .line 1180
    .line 1181
    .line 1182
    add-int/2addr v9, v15

    .line 1183
    invoke-virtual {v7, v9}, Lr/o;->G(I)V

    .line 1184
    .line 1185
    .line 1186
    const v3, 0x68646c72    # 4.3148E24f

    .line 1187
    .line 1188
    .line 1189
    const/4 v13, 0x1

    .line 1190
    goto/16 :goto_e

    .line 1191
    .line 1192
    :cond_40
    move-object/from16 v32, v0

    .line 1193
    .line 1194
    move/from16 v34, v11

    .line 1195
    .line 1196
    move-object/from16 v35, v14

    .line 1197
    .line 1198
    const/16 v21, 0x0

    .line 1199
    .line 1200
    const v29, 0x64617461

    .line 1201
    .line 1202
    .line 1203
    goto :goto_1e

    .line 1204
    :goto_1f
    invoke-virtual {v10, v13}, Lo/B;->e(Lo/B;)Lo/B;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v0

    .line 1208
    move-object v10, v0

    .line 1209
    const/16 v9, 0x8

    .line 1210
    .line 1211
    const/16 v13, 0xc

    .line 1212
    .line 1213
    const/4 v14, 0x4

    .line 1214
    goto/16 :goto_2a

    .line 1215
    .line 1216
    :cond_41
    move-object/from16 v32, v0

    .line 1217
    .line 1218
    move/from16 v34, v11

    .line 1219
    .line 1220
    move-object/from16 v35, v14

    .line 1221
    .line 1222
    const/16 v21, 0x0

    .line 1223
    .line 1224
    const v29, 0x64617461

    .line 1225
    .line 1226
    .line 1227
    const v0, 0x736d7461

    .line 1228
    .line 1229
    .line 1230
    if-ne v8, v0, :cond_50

    .line 1231
    .line 1232
    invoke-virtual {v7, v12}, Lr/o;->G(I)V

    .line 1233
    .line 1234
    .line 1235
    add-int v0, v12, v18

    .line 1236
    .line 1237
    const/16 v3, 0xc

    .line 1238
    .line 1239
    invoke-virtual {v7, v3}, Lr/o;->H(I)V

    .line 1240
    .line 1241
    .line 1242
    :goto_20
    iget v3, v7, Lr/o;->b:I

    .line 1243
    .line 1244
    if-ge v3, v0, :cond_4f

    .line 1245
    .line 1246
    invoke-virtual {v7}, Lr/o;->h()I

    .line 1247
    .line 1248
    .line 1249
    move-result v8

    .line 1250
    invoke-virtual {v7}, Lr/o;->h()I

    .line 1251
    .line 1252
    .line 1253
    move-result v9

    .line 1254
    const v11, 0x73617574

    .line 1255
    .line 1256
    .line 1257
    if-ne v9, v11, :cond_4e

    .line 1258
    .line 1259
    const/16 v9, 0x10

    .line 1260
    .line 1261
    if-ge v8, v9, :cond_42

    .line 1262
    .line 1263
    move-object/from16 v3, v21

    .line 1264
    .line 1265
    const/16 v9, 0x8

    .line 1266
    .line 1267
    const/16 v13, 0xc

    .line 1268
    .line 1269
    const/4 v14, 0x4

    .line 1270
    goto/16 :goto_27

    .line 1271
    .line 1272
    :cond_42
    const/4 v14, 0x4

    .line 1273
    invoke-virtual {v7, v14}, Lr/o;->H(I)V

    .line 1274
    .line 1275
    .line 1276
    const/4 v3, -0x1

    .line 1277
    const/4 v8, 0x0

    .line 1278
    const/4 v11, 0x0

    .line 1279
    :goto_21
    const/4 v13, 0x2

    .line 1280
    if-ge v8, v13, :cond_45

    .line 1281
    .line 1282
    invoke-virtual {v7}, Lr/o;->u()I

    .line 1283
    .line 1284
    .line 1285
    move-result v13

    .line 1286
    invoke-virtual {v7}, Lr/o;->u()I

    .line 1287
    .line 1288
    .line 1289
    move-result v15

    .line 1290
    if-nez v13, :cond_43

    .line 1291
    .line 1292
    move v3, v15

    .line 1293
    goto :goto_22

    .line 1294
    :cond_43
    const/4 v9, 0x1

    .line 1295
    if-ne v13, v9, :cond_44

    .line 1296
    .line 1297
    move v11, v15

    .line 1298
    :cond_44
    :goto_22
    add-int/lit8 v8, v8, 0x1

    .line 1299
    .line 1300
    const/16 v9, 0x10

    .line 1301
    .line 1302
    goto :goto_21

    .line 1303
    :cond_45
    const v8, -0x7fffffff

    .line 1304
    .line 1305
    .line 1306
    const/16 v9, 0xc

    .line 1307
    .line 1308
    if-ne v3, v9, :cond_46

    .line 1309
    .line 1310
    const/16 v0, 0xf0

    .line 1311
    .line 1312
    :goto_23
    const/16 v9, 0x8

    .line 1313
    .line 1314
    const/16 v13, 0xc

    .line 1315
    .line 1316
    goto :goto_25

    .line 1317
    :cond_46
    const/16 v9, 0xd

    .line 1318
    .line 1319
    if-ne v3, v9, :cond_47

    .line 1320
    .line 1321
    const/16 v0, 0x78

    .line 1322
    .line 1323
    goto :goto_23

    .line 1324
    :cond_47
    const/16 v9, 0x15

    .line 1325
    .line 1326
    if-eq v3, v9, :cond_48

    .line 1327
    .line 1328
    move v0, v8

    .line 1329
    goto :goto_23

    .line 1330
    :cond_48
    invoke-virtual {v7}, Lr/o;->a()I

    .line 1331
    .line 1332
    .line 1333
    move-result v3

    .line 1334
    const/16 v9, 0x8

    .line 1335
    .line 1336
    if-lt v3, v9, :cond_49

    .line 1337
    .line 1338
    iget v3, v7, Lr/o;->b:I

    .line 1339
    .line 1340
    add-int/2addr v3, v9

    .line 1341
    if-le v3, v0, :cond_4a

    .line 1342
    .line 1343
    :cond_49
    const/16 v13, 0xc

    .line 1344
    .line 1345
    goto :goto_24

    .line 1346
    :cond_4a
    invoke-virtual {v7}, Lr/o;->h()I

    .line 1347
    .line 1348
    .line 1349
    move-result v0

    .line 1350
    invoke-virtual {v7}, Lr/o;->h()I

    .line 1351
    .line 1352
    .line 1353
    move-result v3

    .line 1354
    const/16 v13, 0xc

    .line 1355
    .line 1356
    if-lt v0, v13, :cond_4c

    .line 1357
    .line 1358
    const v0, 0x73726672

    .line 1359
    .line 1360
    .line 1361
    if-eq v3, v0, :cond_4b

    .line 1362
    .line 1363
    goto :goto_24

    .line 1364
    :cond_4b
    invoke-virtual {v7}, Lr/o;->v()I

    .line 1365
    .line 1366
    .line 1367
    move-result v0

    .line 1368
    goto :goto_25

    .line 1369
    :cond_4c
    :goto_24
    move v0, v8

    .line 1370
    :goto_25
    if-ne v0, v8, :cond_4d

    .line 1371
    .line 1372
    :goto_26
    move-object/from16 v3, v21

    .line 1373
    .line 1374
    goto :goto_27

    .line 1375
    :cond_4d
    new-instance v3, Lo/B;

    .line 1376
    .line 1377
    new-instance v8, Li0/d;

    .line 1378
    .line 1379
    int-to-float v0, v0

    .line 1380
    invoke-direct {v8, v0, v11}, Li0/d;-><init>(FI)V

    .line 1381
    .line 1382
    .line 1383
    const/4 v0, 0x1

    .line 1384
    new-array v11, v0, [Lo/A;

    .line 1385
    .line 1386
    const/16 v30, 0x0

    .line 1387
    .line 1388
    aput-object v8, v11, v30

    .line 1389
    .line 1390
    invoke-direct {v3, v11}, Lo/B;-><init>([Lo/A;)V

    .line 1391
    .line 1392
    .line 1393
    goto :goto_27

    .line 1394
    :cond_4e
    const/16 v9, 0x8

    .line 1395
    .line 1396
    const/16 v13, 0xc

    .line 1397
    .line 1398
    const/4 v14, 0x4

    .line 1399
    add-int/2addr v3, v8

    .line 1400
    invoke-virtual {v7, v3}, Lr/o;->G(I)V

    .line 1401
    .line 1402
    .line 1403
    goto/16 :goto_20

    .line 1404
    .line 1405
    :cond_4f
    const/16 v9, 0x8

    .line 1406
    .line 1407
    const/16 v13, 0xc

    .line 1408
    .line 1409
    const/4 v14, 0x4

    .line 1410
    goto :goto_26

    .line 1411
    :goto_27
    invoke-virtual {v10, v3}, Lo/B;->e(Lo/B;)Lo/B;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v0

    .line 1415
    :goto_28
    move-object v10, v0

    .line 1416
    goto :goto_2a

    .line 1417
    :cond_50
    const/16 v9, 0x8

    .line 1418
    .line 1419
    const/16 v13, 0xc

    .line 1420
    .line 1421
    const/4 v14, 0x4

    .line 1422
    const v0, -0x56878686

    .line 1423
    .line 1424
    .line 1425
    if-ne v8, v0, :cond_51

    .line 1426
    .line 1427
    invoke-virtual {v7}, Lr/o;->r()S

    .line 1428
    .line 1429
    .line 1430
    move-result v0

    .line 1431
    const/4 v3, 0x2

    .line 1432
    invoke-virtual {v7, v3}, Lr/o;->H(I)V

    .line 1433
    .line 1434
    .line 1435
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 1436
    .line 1437
    invoke-virtual {v7, v0, v3}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v0

    .line 1441
    const/16 v3, 0x2b

    .line 1442
    .line 1443
    invoke-virtual {v0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 1444
    .line 1445
    .line 1446
    move-result v3

    .line 1447
    const/16 v8, 0x2d

    .line 1448
    .line 1449
    invoke-virtual {v0, v8}, Ljava/lang/String;->lastIndexOf(I)I

    .line 1450
    .line 1451
    .line 1452
    move-result v8

    .line 1453
    invoke-static {v3, v8}, Ljava/lang/Math;->max(II)I

    .line 1454
    .line 1455
    .line 1456
    move-result v3

    .line 1457
    const/4 v11, 0x0

    .line 1458
    :try_start_6
    invoke-virtual {v0, v11, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v8

    .line 1462
    invoke-static {v8}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 1463
    .line 1464
    .line 1465
    move-result v8

    .line 1466
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1467
    .line 1468
    .line 1469
    move-result v11

    .line 1470
    const/4 v15, 0x1

    .line 1471
    sub-int/2addr v11, v15

    .line 1472
    invoke-virtual {v0, v3, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1473
    .line 1474
    .line 1475
    move-result-object v0

    .line 1476
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 1477
    .line 1478
    .line 1479
    move-result v0

    .line 1480
    new-instance v3, Lo/B;

    .line 1481
    .line 1482
    new-instance v11, Ls/e;

    .line 1483
    .line 1484
    invoke-direct {v11, v8, v0}, Ls/e;-><init>(FF)V

    .line 1485
    .line 1486
    .line 1487
    new-array v0, v15, [Lo/A;

    .line 1488
    .line 1489
    const/16 v30, 0x0

    .line 1490
    .line 1491
    aput-object v11, v0, v30

    .line 1492
    .line 1493
    invoke-direct {v3, v0}, Lo/B;-><init>([Lo/A;)V
    :try_end_6
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_6 .. :try_end_6} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_6 .. :try_end_6} :catch_0

    .line 1494
    .line 1495
    .line 1496
    goto :goto_29

    .line 1497
    :catch_0
    move-object/from16 v3, v21

    .line 1498
    .line 1499
    :goto_29
    invoke-virtual {v10, v3}, Lo/B;->e(Lo/B;)Lo/B;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v0

    .line 1503
    goto :goto_28

    .line 1504
    :cond_51
    :goto_2a
    add-int v12, v12, v18

    .line 1505
    .line 1506
    invoke-virtual {v7, v12}, Lr/o;->G(I)V

    .line 1507
    .line 1508
    .line 1509
    move-object/from16 v0, v32

    .line 1510
    .line 1511
    move/from16 v11, v34

    .line 1512
    .line 1513
    move-object/from16 v14, v35

    .line 1514
    .line 1515
    const/4 v3, 0x0

    .line 1516
    const/4 v13, 0x1

    .line 1517
    goto/16 :goto_d

    .line 1518
    .line 1519
    :cond_52
    move-object/from16 v32, v0

    .line 1520
    .line 1521
    move/from16 v34, v11

    .line 1522
    .line 1523
    move-object/from16 v35, v14

    .line 1524
    .line 1525
    const/16 v21, 0x0

    .line 1526
    .line 1527
    invoke-virtual {v6, v10}, LT/w;->b(Lo/B;)V

    .line 1528
    .line 1529
    .line 1530
    move-object v0, v10

    .line 1531
    goto :goto_2b

    .line 1532
    :cond_53
    move-object/from16 v32, v0

    .line 1533
    .line 1534
    move/from16 v34, v11

    .line 1535
    .line 1536
    move-object/from16 v35, v14

    .line 1537
    .line 1538
    const/16 v21, 0x0

    .line 1539
    .line 1540
    move-object/from16 v0, v21

    .line 1541
    .line 1542
    :goto_2b
    new-instance v3, Lo/B;

    .line 1543
    .line 1544
    const v7, 0x6d766864

    .line 1545
    .line 1546
    .line 1547
    invoke-virtual {v5, v7}, Ls/b;->i(I)Ls/c;

    .line 1548
    .line 1549
    .line 1550
    move-result-object v7

    .line 1551
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1552
    .line 1553
    .line 1554
    iget-object v7, v7, Ls/c;->l:Lr/o;

    .line 1555
    .line 1556
    invoke-static {v7}, Ln0/f;->d(Lr/o;)Ls/f;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v7

    .line 1560
    const/4 v9, 0x1

    .line 1561
    new-array v8, v9, [Lo/A;

    .line 1562
    .line 1563
    const/16 v30, 0x0

    .line 1564
    .line 1565
    aput-object v7, v8, v30

    .line 1566
    .line 1567
    invoke-direct {v3, v8}, Lo/B;-><init>([Lo/A;)V

    .line 1568
    .line 1569
    .line 1570
    and-int/lit8 v7, v20, 0x1

    .line 1571
    .line 1572
    if-eqz v7, :cond_54

    .line 1573
    .line 1574
    const/4 v10, 0x1

    .line 1575
    goto :goto_2c

    .line 1576
    :cond_54
    const/4 v10, 0x0

    .line 1577
    :goto_2c
    new-instance v12, LA0/a;

    .line 1578
    .line 1579
    const/16 v9, 0x15

    .line 1580
    .line 1581
    invoke-direct {v12, v9}, LA0/a;-><init>(I)V

    .line 1582
    .line 1583
    .line 1584
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    const/4 v9, 0x0

    .line 1590
    move/from16 v11, v34

    .line 1591
    .line 1592
    invoke-static/range {v5 .. v12}, Ln0/f;->g(Ls/b;LT/w;JLo/k;ZZLR0/d;)Ljava/util/ArrayList;

    .line 1593
    .line 1594
    .line 1595
    move-result-object v5

    .line 1596
    iget-boolean v7, v1, Ln0/n;->x:Z

    .line 1597
    .line 1598
    if-eqz v7, :cond_56

    .line 1599
    .line 1600
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1601
    .line 1602
    .line 1603
    move-result v7

    .line 1604
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1605
    .line 1606
    .line 1607
    move-result v8

    .line 1608
    if-ne v7, v8, :cond_55

    .line 1609
    .line 1610
    const/4 v7, 0x1

    .line 1611
    goto :goto_2d

    .line 1612
    :cond_55
    const/4 v7, 0x0

    .line 1613
    :goto_2d
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1614
    .line 1615
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1616
    .line 1617
    .line 1618
    move-result v8

    .line 1619
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1620
    .line 1621
    .line 1622
    move-result v9

    .line 1623
    new-instance v10, Ljava/lang/StringBuilder;

    .line 1624
    .line 1625
    const-string v11, "The number of auxiliary track types from metadata ("

    .line 1626
    .line 1627
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1628
    .line 1629
    .line 1630
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1631
    .line 1632
    .line 1633
    const-string v8, ") is not same as the number of editable video tracks ("

    .line 1634
    .line 1635
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1636
    .line 1637
    .line 1638
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1639
    .line 1640
    .line 1641
    const-string v8, ")"

    .line 1642
    .line 1643
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1644
    .line 1645
    .line 1646
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v8

    .line 1650
    invoke-static {v8, v7}, Lr/k;->f(Ljava/lang/String;Z)V

    .line 1651
    .line 1652
    .line 1653
    :cond_56
    const/4 v9, 0x0

    .line 1654
    const/4 v10, 0x0

    .line 1655
    const/4 v11, -0x1

    .line 1656
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    :goto_2e
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1662
    .line 1663
    .line 1664
    move-result v14

    .line 1665
    if-ge v9, v14, :cond_6a

    .line 1666
    .line 1667
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v14

    .line 1671
    check-cast v14, Ln0/u;

    .line 1672
    .line 1673
    iget v15, v14, Ln0/u;->b:I

    .line 1674
    .line 1675
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    iget v7, v14, Ln0/u;->e:I

    .line 1681
    .line 1682
    if-nez v15, :cond_57

    .line 1683
    .line 1684
    move-object/from16 v22, v0

    .line 1685
    .line 1686
    move-object v15, v2

    .line 1687
    move-object v2, v3

    .line 1688
    move-object/from16 v23, v5

    .line 1689
    .line 1690
    move-object/from16 v3, v35

    .line 1691
    .line 1692
    const/4 v0, -0x1

    .line 1693
    const/4 v14, 0x3

    .line 1694
    goto/16 :goto_39

    .line 1695
    .line 1696
    :cond_57
    iget-object v8, v14, Ln0/u;->a:Ln0/r;

    .line 1697
    .line 1698
    move-object v15, v2

    .line 1699
    move-object/from16 v22, v3

    .line 1700
    .line 1701
    iget-wide v2, v8, Ln0/r;->e:J

    .line 1702
    .line 1703
    move-wide/from16 v23, v2

    .line 1704
    .line 1705
    iget-object v2, v8, Ln0/r;->g:Lo/n;

    .line 1706
    .line 1707
    iget v3, v8, Ln0/r;->b:I

    .line 1708
    .line 1709
    cmp-long v25, v23, v18

    .line 1710
    .line 1711
    if-eqz v25, :cond_58

    .line 1712
    .line 1713
    move-wide/from16 v38, v23

    .line 1714
    .line 1715
    move-object/from16 v23, v5

    .line 1716
    .line 1717
    move-object/from16 v24, v6

    .line 1718
    .line 1719
    move-wide/from16 v5, v38

    .line 1720
    .line 1721
    goto :goto_2f

    .line 1722
    :cond_58
    move-object/from16 v23, v5

    .line 1723
    .line 1724
    move-object/from16 v24, v6

    .line 1725
    .line 1726
    iget-wide v5, v14, Ln0/u;->h:J

    .line 1727
    .line 1728
    :goto_2f
    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 1729
    .line 1730
    .line 1731
    move-result-wide v12

    .line 1732
    move/from16 v25, v7

    .line 1733
    .line 1734
    new-instance v7, Ln0/m;

    .line 1735
    .line 1736
    move-wide/from16 v26, v12

    .line 1737
    .line 1738
    iget-object v12, v1, Ln0/n;->z:LT/q;

    .line 1739
    .line 1740
    add-int/lit8 v13, v10, 0x1

    .line 1741
    .line 1742
    invoke-interface {v12, v10, v3}, LT/q;->E(II)LT/I;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v10

    .line 1746
    invoke-direct {v7, v8, v14, v10}, Ln0/m;-><init>(Ln0/r;Ln0/u;LT/I;)V

    .line 1747
    .line 1748
    .line 1749
    const-string v8, "audio/true-hd"

    .line 1750
    .line 1751
    iget-object v10, v2, Lo/n;->n:Ljava/lang/String;

    .line 1752
    .line 1753
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1754
    .line 1755
    .line 1756
    move-result v8

    .line 1757
    if-eqz v8, :cond_59

    .line 1758
    .line 1759
    mul-int/lit8 v8, v25, 0x10

    .line 1760
    .line 1761
    goto :goto_30

    .line 1762
    :cond_59
    add-int/lit8 v8, v25, 0x1e

    .line 1763
    .line 1764
    :goto_30
    invoke-virtual {v2}, Lo/n;->a()Lo/m;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v10

    .line 1768
    iput v8, v10, Lo/m;->n:I

    .line 1769
    .line 1770
    const/4 v8, 0x2

    .line 1771
    if-ne v3, v8, :cond_5e

    .line 1772
    .line 1773
    iget v8, v2, Lo/n;->f:I

    .line 1774
    .line 1775
    and-int/lit8 v12, v20, 0x8

    .line 1776
    .line 1777
    if-eqz v12, :cond_5b

    .line 1778
    .line 1779
    const/4 v12, -0x1

    .line 1780
    if-ne v11, v12, :cond_5a

    .line 1781
    .line 1782
    const/4 v12, 0x1

    .line 1783
    goto :goto_31

    .line 1784
    :cond_5a
    const/4 v12, 0x2

    .line 1785
    :goto_31
    or-int/2addr v8, v12

    .line 1786
    :cond_5b
    iget v2, v2, Lo/n;->w:F

    .line 1787
    .line 1788
    const/high16 v12, -0x40800000    # -1.0f

    .line 1789
    .line 1790
    cmpl-float v2, v2, v12

    .line 1791
    .line 1792
    if-nez v2, :cond_5c

    .line 1793
    .line 1794
    cmp-long v2, v5, v16

    .line 1795
    .line 1796
    if-lez v2, :cond_5c

    .line 1797
    .line 1798
    iget v2, v14, Ln0/u;->b:I

    .line 1799
    .line 1800
    if-lez v2, :cond_5c

    .line 1801
    .line 1802
    int-to-float v2, v2

    .line 1803
    long-to-float v5, v5

    .line 1804
    const v6, 0x49742400    # 1000000.0f

    .line 1805
    .line 1806
    .line 1807
    div-float/2addr v5, v6

    .line 1808
    div-float/2addr v2, v5

    .line 1809
    iput v2, v10, Lo/m;->v:F

    .line 1810
    .line 1811
    :cond_5c
    iget-boolean v2, v1, Ln0/n;->x:Z

    .line 1812
    .line 1813
    if-eqz v2, :cond_5d

    .line 1814
    .line 1815
    const v2, 0x8000

    .line 1816
    .line 1817
    .line 1818
    or-int/2addr v8, v2

    .line 1819
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1820
    .line 1821
    .line 1822
    move-result-object v2

    .line 1823
    check-cast v2, Ljava/lang/Integer;

    .line 1824
    .line 1825
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 1826
    .line 1827
    .line 1828
    move-result v2

    .line 1829
    iput v2, v10, Lo/m;->g:I

    .line 1830
    .line 1831
    :cond_5d
    iput v8, v10, Lo/m;->f:I

    .line 1832
    .line 1833
    :cond_5e
    const/4 v2, 0x1

    .line 1834
    move-object/from16 v6, v24

    .line 1835
    .line 1836
    if-ne v3, v2, :cond_5f

    .line 1837
    .line 1838
    iget v2, v6, LT/w;->a:I

    .line 1839
    .line 1840
    const/4 v12, -0x1

    .line 1841
    if-eq v2, v12, :cond_5f

    .line 1842
    .line 1843
    iget v5, v6, LT/w;->b:I

    .line 1844
    .line 1845
    if-eq v5, v12, :cond_5f

    .line 1846
    .line 1847
    iput v2, v10, Lo/m;->E:I

    .line 1848
    .line 1849
    iput v5, v10, Lo/m;->F:I

    .line 1850
    .line 1851
    :cond_5f
    iget-object v2, v1, Ln0/n;->i:Ljava/util/ArrayList;

    .line 1852
    .line 1853
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1854
    .line 1855
    .line 1856
    move-result v5

    .line 1857
    if-eqz v5, :cond_60

    .line 1858
    .line 1859
    move-object/from16 v5, v21

    .line 1860
    .line 1861
    :goto_32
    move-object/from16 v2, v22

    .line 1862
    .line 1863
    goto :goto_33

    .line 1864
    :cond_60
    new-instance v5, Lo/B;

    .line 1865
    .line 1866
    invoke-direct {v5, v2}, Lo/B;-><init>(Ljava/util/List;)V

    .line 1867
    .line 1868
    .line 1869
    goto :goto_32

    .line 1870
    :goto_33
    filled-new-array {v5, v0, v2}, [Lo/B;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v5

    .line 1874
    new-instance v8, Lo/B;

    .line 1875
    .line 1876
    const/4 v12, 0x0

    .line 1877
    new-array v14, v12, [Lo/A;

    .line 1878
    .line 1879
    invoke-direct {v8, v14}, Lo/B;-><init>([Lo/A;)V

    .line 1880
    .line 1881
    .line 1882
    if-eqz v15, :cond_64

    .line 1883
    .line 1884
    const/4 v12, 0x0

    .line 1885
    :goto_34
    iget-object v14, v15, Lo/B;->j:[Lo/A;

    .line 1886
    .line 1887
    move-object/from16 v22, v0

    .line 1888
    .line 1889
    array-length v0, v14

    .line 1890
    if-ge v12, v0, :cond_65

    .line 1891
    .line 1892
    aget-object v0, v14, v12

    .line 1893
    .line 1894
    instance-of v14, v0, Ls/a;

    .line 1895
    .line 1896
    if-eqz v14, :cond_63

    .line 1897
    .line 1898
    check-cast v0, Ls/a;

    .line 1899
    .line 1900
    iget-object v14, v0, Ls/a;->j:Ljava/lang/String;

    .line 1901
    .line 1902
    move-object/from16 v24, v0

    .line 1903
    .line 1904
    const-string v0, "com.android.capture.fps"

    .line 1905
    .line 1906
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1907
    .line 1908
    .line 1909
    move-result v0

    .line 1910
    if-eqz v0, :cond_62

    .line 1911
    .line 1912
    const/4 v0, 0x2

    .line 1913
    if-ne v3, v0, :cond_61

    .line 1914
    .line 1915
    const/4 v0, 0x1

    .line 1916
    new-array v14, v0, [Lo/A;

    .line 1917
    .line 1918
    const/16 v30, 0x0

    .line 1919
    .line 1920
    aput-object v24, v14, v30

    .line 1921
    .line 1922
    invoke-virtual {v8, v14}, Lo/B;->d([Lo/A;)Lo/B;

    .line 1923
    .line 1924
    .line 1925
    move-result-object v8

    .line 1926
    goto :goto_35

    .line 1927
    :cond_61
    const/16 v30, 0x0

    .line 1928
    .line 1929
    goto :goto_35

    .line 1930
    :cond_62
    const/4 v0, 0x1

    .line 1931
    const/16 v30, 0x0

    .line 1932
    .line 1933
    new-array v14, v0, [Lo/A;

    .line 1934
    .line 1935
    aput-object v24, v14, v30

    .line 1936
    .line 1937
    invoke-virtual {v8, v14}, Lo/B;->d([Lo/A;)Lo/B;

    .line 1938
    .line 1939
    .line 1940
    move-result-object v0

    .line 1941
    move-object v8, v0

    .line 1942
    :cond_63
    :goto_35
    add-int/lit8 v12, v12, 0x1

    .line 1943
    .line 1944
    move-object/from16 v0, v22

    .line 1945
    .line 1946
    goto :goto_34

    .line 1947
    :cond_64
    move-object/from16 v22, v0

    .line 1948
    .line 1949
    :cond_65
    const/4 v0, 0x0

    .line 1950
    const/4 v14, 0x3

    .line 1951
    :goto_36
    if-ge v0, v14, :cond_66

    .line 1952
    .line 1953
    aget-object v12, v5, v0

    .line 1954
    .line 1955
    invoke-virtual {v8, v12}, Lo/B;->e(Lo/B;)Lo/B;

    .line 1956
    .line 1957
    .line 1958
    move-result-object v8

    .line 1959
    add-int/lit8 v0, v0, 0x1

    .line 1960
    .line 1961
    goto :goto_36

    .line 1962
    :cond_66
    iget-object v0, v8, Lo/B;->j:[Lo/A;

    .line 1963
    .line 1964
    array-length v0, v0

    .line 1965
    if-lez v0, :cond_67

    .line 1966
    .line 1967
    iput-object v8, v10, Lo/m;->k:Lo/B;

    .line 1968
    .line 1969
    :cond_67
    iget-object v0, v7, Ln0/m;->c:LT/I;

    .line 1970
    .line 1971
    invoke-static {v10, v0}, LB/z;->p(Lo/m;LT/I;)V

    .line 1972
    .line 1973
    .line 1974
    const/4 v0, 0x2

    .line 1975
    if-ne v3, v0, :cond_69

    .line 1976
    .line 1977
    const/4 v0, -0x1

    .line 1978
    if-ne v11, v0, :cond_68

    .line 1979
    .line 1980
    invoke-virtual/range {v35 .. v35}, Ljava/util/ArrayList;->size()I

    .line 1981
    .line 1982
    .line 1983
    move-result v11

    .line 1984
    :cond_68
    :goto_37
    move-object/from16 v3, v35

    .line 1985
    .line 1986
    goto :goto_38

    .line 1987
    :cond_69
    const/4 v0, -0x1

    .line 1988
    goto :goto_37

    .line 1989
    :goto_38
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1990
    .line 1991
    .line 1992
    move v10, v13

    .line 1993
    move-wide/from16 v12, v26

    .line 1994
    .line 1995
    :goto_39
    add-int/lit8 v9, v9, 0x1

    .line 1996
    .line 1997
    move-object/from16 v35, v3

    .line 1998
    .line 1999
    move-object/from16 v0, v22

    .line 2000
    .line 2001
    move-object/from16 v5, v23

    .line 2002
    .line 2003
    move-object v3, v2

    .line 2004
    move-object v2, v15

    .line 2005
    goto/16 :goto_2e

    .line 2006
    .line 2007
    :cond_6a
    move-object/from16 v3, v35

    .line 2008
    .line 2009
    const/4 v0, -0x1

    .line 2010
    iput v11, v1, Ln0/n;->C:I

    .line 2011
    .line 2012
    iput-wide v12, v1, Ln0/n;->D:J

    .line 2013
    .line 2014
    const/4 v11, 0x0

    .line 2015
    new-array v2, v11, [Ln0/m;

    .line 2016
    .line 2017
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 2018
    .line 2019
    .line 2020
    move-result-object v2

    .line 2021
    check-cast v2, [Ln0/m;

    .line 2022
    .line 2023
    iput-object v2, v1, Ln0/n;->A:[Ln0/m;

    .line 2024
    .line 2025
    array-length v3, v2

    .line 2026
    new-array v3, v3, [[J

    .line 2027
    .line 2028
    array-length v4, v2

    .line 2029
    new-array v4, v4, [I

    .line 2030
    .line 2031
    array-length v5, v2

    .line 2032
    new-array v5, v5, [J

    .line 2033
    .line 2034
    array-length v6, v2

    .line 2035
    new-array v6, v6, [Z

    .line 2036
    .line 2037
    const/4 v11, 0x0

    .line 2038
    :goto_3a
    array-length v7, v2

    .line 2039
    if-ge v11, v7, :cond_6b

    .line 2040
    .line 2041
    aget-object v7, v2, v11

    .line 2042
    .line 2043
    iget-object v7, v7, Ln0/m;->b:Ln0/u;

    .line 2044
    .line 2045
    iget v7, v7, Ln0/u;->b:I

    .line 2046
    .line 2047
    new-array v7, v7, [J

    .line 2048
    .line 2049
    aput-object v7, v3, v11

    .line 2050
    .line 2051
    aget-object v7, v2, v11

    .line 2052
    .line 2053
    iget-object v7, v7, Ln0/m;->b:Ln0/u;

    .line 2054
    .line 2055
    iget-object v7, v7, Ln0/u;->f:[J

    .line 2056
    .line 2057
    const/16 v30, 0x0

    .line 2058
    .line 2059
    aget-wide v8, v7, v30

    .line 2060
    .line 2061
    aput-wide v8, v5, v11

    .line 2062
    .line 2063
    add-int/lit8 v11, v11, 0x1

    .line 2064
    .line 2065
    goto :goto_3a

    .line 2066
    :cond_6b
    const/4 v11, 0x0

    .line 2067
    :goto_3b
    array-length v7, v2

    .line 2068
    if-ge v11, v7, :cond_6f

    .line 2069
    .line 2070
    const-wide v7, 0x7fffffffffffffffL

    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    move v10, v0

    .line 2076
    const/4 v9, 0x0

    .line 2077
    :goto_3c
    array-length v12, v2

    .line 2078
    if-ge v9, v12, :cond_6d

    .line 2079
    .line 2080
    aget-boolean v12, v6, v9

    .line 2081
    .line 2082
    if-nez v12, :cond_6c

    .line 2083
    .line 2084
    aget-wide v12, v5, v9

    .line 2085
    .line 2086
    cmp-long v14, v12, v7

    .line 2087
    .line 2088
    if-gtz v14, :cond_6c

    .line 2089
    .line 2090
    move v10, v9

    .line 2091
    move-wide v7, v12

    .line 2092
    :cond_6c
    add-int/lit8 v9, v9, 0x1

    .line 2093
    .line 2094
    goto :goto_3c

    .line 2095
    :cond_6d
    aget v7, v4, v10

    .line 2096
    .line 2097
    aget-object v8, v3, v10

    .line 2098
    .line 2099
    aput-wide v16, v8, v7

    .line 2100
    .line 2101
    aget-object v9, v2, v10

    .line 2102
    .line 2103
    iget-object v9, v9, Ln0/m;->b:Ln0/u;

    .line 2104
    .line 2105
    iget-object v12, v9, Ln0/u;->d:[I

    .line 2106
    .line 2107
    aget v12, v12, v7

    .line 2108
    .line 2109
    int-to-long v12, v12

    .line 2110
    add-long v16, v16, v12

    .line 2111
    .line 2112
    const/16 v31, 0x1

    .line 2113
    .line 2114
    add-int/lit8 v7, v7, 0x1

    .line 2115
    .line 2116
    aput v7, v4, v10

    .line 2117
    .line 2118
    array-length v8, v8

    .line 2119
    if-ge v7, v8, :cond_6e

    .line 2120
    .line 2121
    iget-object v8, v9, Ln0/u;->f:[J

    .line 2122
    .line 2123
    aget-wide v7, v8, v7

    .line 2124
    .line 2125
    aput-wide v7, v5, v10

    .line 2126
    .line 2127
    goto :goto_3b

    .line 2128
    :cond_6e
    aput-boolean v31, v6, v10

    .line 2129
    .line 2130
    add-int/lit8 v11, v11, 0x1

    .line 2131
    .line 2132
    goto :goto_3b

    .line 2133
    :cond_6f
    iput-object v3, v1, Ln0/n;->B:[[J

    .line 2134
    .line 2135
    iget-object v0, v1, Ln0/n;->z:LT/q;

    .line 2136
    .line 2137
    invoke-interface {v0}, LT/q;->k()V

    .line 2138
    .line 2139
    .line 2140
    iget-object v0, v1, Ln0/n;->z:LT/q;

    .line 2141
    .line 2142
    invoke-interface {v0, v1}, LT/q;->s(LT/C;)V

    .line 2143
    .line 2144
    .line 2145
    :goto_3d
    invoke-virtual/range {v32 .. v32}, Ljava/util/ArrayDeque;->clear()V

    .line 2146
    .line 2147
    .line 2148
    iget-boolean v0, v1, Ln0/n;->v:Z

    .line 2149
    .line 2150
    if-nez v0, :cond_0

    .line 2151
    .line 2152
    const/4 v0, 0x2

    .line 2153
    iput v0, v1, Ln0/n;->k:I

    .line 2154
    .line 2155
    goto/16 :goto_0

    .line 2156
    .line 2157
    :cond_70
    move-object/from16 v32, v0

    .line 2158
    .line 2159
    invoke-virtual/range {v32 .. v32}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 2160
    .line 2161
    .line 2162
    move-result v0

    .line 2163
    if-nez v0, :cond_0

    .line 2164
    .line 2165
    invoke-virtual/range {v32 .. v32}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 2166
    .line 2167
    .line 2168
    move-result-object v0

    .line 2169
    check-cast v0, Ls/b;

    .line 2170
    .line 2171
    iget-object v0, v0, Ls/b;->n:Ljava/util/ArrayList;

    .line 2172
    .line 2173
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2174
    .line 2175
    .line 2176
    goto/16 :goto_0

    .line 2177
    .line 2178
    :cond_71
    iget v0, v1, Ln0/n;->k:I

    .line 2179
    .line 2180
    const/4 v13, 0x2

    .line 2181
    if-eq v0, v13, :cond_72

    .line 2182
    .line 2183
    const/4 v11, 0x0

    .line 2184
    iput v11, v1, Ln0/n;->k:I

    .line 2185
    .line 2186
    iput v11, v1, Ln0/n;->n:I

    .line 2187
    .line 2188
    :cond_72
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
