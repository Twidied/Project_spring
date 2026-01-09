package com.diego.project_spring.infrastructure.di;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.diego.project_spring.domain.model.Hero;
import com.diego.project_spring.domain.model.IArma;
import com.diego.project_spring.domain.model.Skill;

@Configuration
public class SkillConfig {

    @Bean
    public List<Skill> stackSkillDefault() {
        Skill skill = new Skill();
        skill.setDamage(10);
        skill.setName("Golpe Suave");
        return List.of(skill);
    }

    @Bean
    public Hero heroDefault(List<Skill> skills, @Qualifier("canonDePlasma") IArma arma) {
        Hero hero = new Hero(skills, arma);
        hero.setName("Son ponscio");
        return hero;
    }
}
