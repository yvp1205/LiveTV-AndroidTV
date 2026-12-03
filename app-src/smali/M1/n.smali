.class public final LM1/n;
.super LM1/c;
.source "SourceFile"


# instance fields
.field public final t:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LM1/c;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, LM1/n;->t:I

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eq p2, v0, :cond_1

    .line 8
    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v0, "Buffered channel capacity must be at least 1, but "

    .line 15
    .line 16
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, " was specified"

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p2

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string p2, "This implementation does not support suspension for senders, use "

    .line 44
    .line 45
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-class p2, LM1/c;

    .line 49
    .line 50
    invoke-static {p2}, LE1/l;->a(Ljava/lang/Class;)LE1/e;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p2}, LE1/e;->b()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p2, " instead"

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p2
.end method


# virtual methods
.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v8, Lu1/g;->a:Lu1/g;

    .line 4
    .line 5
    iget v1, v0, LM1/n;->t:I

    .line 6
    .line 7
    const/4 v9, 0x3

    .line 8
    if-ne v1, v9, :cond_1

    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, LM1/c;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    instance-of v2, v1, LM1/i;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    instance-of v2, v1, LM1/h;

    .line 19
    .line 20
    if-eqz v2, :cond_e

    .line 21
    .line 22
    :cond_0
    move-object v8, v1

    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :cond_1
    sget-object v6, LM1/e;->d:LP1/x;

    .line 26
    .line 27
    sget-object v1, LM1/c;->o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, LM1/k;

    .line 34
    .line 35
    :cond_2
    :goto_0
    sget-object v2, LM1/c;->k:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    const-wide v4, 0xfffffffffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v4, v2

    .line 47
    const/4 v7, 0x0

    .line 48
    invoke-virtual {v0, v2, v3, v7}, LM1/c;->o(JZ)Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    sget v10, LM1/e;->b:I

    .line 53
    .line 54
    int-to-long v11, v10

    .line 55
    div-long v2, v4, v11

    .line 56
    .line 57
    rem-long v13, v4, v11

    .line 58
    .line 59
    long-to-int v13, v13

    .line 60
    iget-wide v14, v1, LP1/v;->c:J

    .line 61
    .line 62
    cmp-long v14, v14, v2

    .line 63
    .line 64
    if-eqz v14, :cond_4

    .line 65
    .line 66
    invoke-static {v0, v2, v3, v1}, LM1/c;->a(LM1/c;JLM1/k;)LM1/k;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v2, :cond_3

    .line 71
    .line 72
    if-eqz v7, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, LM1/c;->l()Ljava/lang/Throwable;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    new-instance v8, LM1/h;

    .line 79
    .line 80
    invoke-direct {v8, v1}, LM1/h;-><init>(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_2

    .line 84
    .line 85
    :cond_3
    move-object v1, v2

    .line 86
    :cond_4
    move-object/from16 v3, p1

    .line 87
    .line 88
    move v2, v13

    .line 89
    invoke-static/range {v0 .. v7}, LM1/c;->c(LM1/c;LM1/k;ILjava/lang/Object;JLjava/lang/Object;Z)I

    .line 90
    .line 91
    .line 92
    move-result v13

    .line 93
    if-eqz v13, :cond_d

    .line 94
    .line 95
    const/4 v3, 0x1

    .line 96
    if-eq v13, v3, :cond_e

    .line 97
    .line 98
    const/4 v3, 0x2

    .line 99
    if-eq v13, v3, :cond_9

    .line 100
    .line 101
    if-eq v13, v9, :cond_8

    .line 102
    .line 103
    const/4 v2, 0x4

    .line 104
    if-eq v13, v2, :cond_6

    .line 105
    .line 106
    const/4 v2, 0x5

    .line 107
    if-eq v13, v2, :cond_5

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    invoke-virtual {v1}, LP1/d;->a()V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_6
    sget-object v2, LM1/c;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 115
    .line 116
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    cmp-long v2, v4, v2

    .line 121
    .line 122
    if-gez v2, :cond_7

    .line 123
    .line 124
    invoke-virtual {v1}, LP1/d;->a()V

    .line 125
    .line 126
    .line 127
    :cond_7
    invoke-virtual {v0}, LM1/c;->l()Ljava/lang/Throwable;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    new-instance v8, LM1/h;

    .line 132
    .line 133
    invoke-direct {v8, v1}, LM1/h;-><init>(Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 138
    .line 139
    const-string v2, "unexpected"

    .line 140
    .line 141
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw v1

    .line 145
    :cond_9
    if-eqz v7, :cond_a

    .line 146
    .line 147
    invoke-virtual {v1}, LP1/v;->h()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, LM1/c;->l()Ljava/lang/Throwable;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    new-instance v8, LM1/h;

    .line 155
    .line 156
    invoke-direct {v8, v1}, LM1/h;-><init>(Ljava/lang/Throwable;)V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_a
    instance-of v3, v6, LK1/d0;

    .line 161
    .line 162
    if-eqz v3, :cond_b

    .line 163
    .line 164
    check-cast v6, LK1/d0;

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_b
    const/4 v6, 0x0

    .line 168
    :goto_1
    if-eqz v6, :cond_c

    .line 169
    .line 170
    add-int v13, v2, v10

    .line 171
    .line 172
    invoke-interface {v6, v1, v13}, LK1/d0;->a(LM1/k;I)V

    .line 173
    .line 174
    .line 175
    :cond_c
    iget-wide v3, v1, LP1/v;->c:J

    .line 176
    .line 177
    mul-long/2addr v3, v11

    .line 178
    int-to-long v1, v2

    .line 179
    add-long/2addr v3, v1

    .line 180
    invoke-virtual {v0, v3, v4}, LM1/c;->g(J)V

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_d
    invoke-virtual {v1}, LP1/d;->a()V

    .line 185
    .line 186
    .line 187
    :cond_e
    :goto_2
    return-object v8
.end method

.method public final q()Z
    .locals 2

    .line 1
    iget v0, p0, LM1/n;->t:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method
