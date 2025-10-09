package io.github.paulpope.lingonova.auth.dto.mappers;

import io.github.paulpope.lingonova.auth.dto.UserSummary;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.core.mappers.SummaryMapper;

public interface UserSummaryMapper extends SummaryMapper<UserSummary, User> { }
