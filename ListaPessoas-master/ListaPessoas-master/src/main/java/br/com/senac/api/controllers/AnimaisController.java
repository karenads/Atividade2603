package br.com.senac.api.controllers;

import br.com.senac.api.dtos.AnimaisRequestDTO;
import br.com.senac.api.entidades.Animais;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import br.com.senac.api.repositorios.animalRepositorio;

import java.util.List;


@Controller
@RequestMapping("/animais")
@CrossOrigin
public class AnimaisController {

        private animalRepositorio animalRepositorio;

        public AnimaisController(animalRepositorio animalRepositorio) {
            this.animalRepositorio = animalRepositorio;
        }

        @GetMapping("/listar")
        public ResponseEntity<List<Animais>> listar() {
            List<Animais> animalList = animalRepositorio.findAll();
            if (animalList.isEmpty()) {
                return ResponseEntity.status(204).body(null);
            }
            return ResponseEntity.ok(animalList);
        }


        @PostMapping("/criar")

        public ResponseEntity<Animais> criar(
                @RequestBody AnimaisRequestDTO animais) {

            Animais animalPersist = new Animais();
            animalPersist.setNome(animais.getNome());
            animalPersist.setNome(animais.getNome());

            Animais retorno = animalRepositorio.save(animalPersist);

            return ResponseEntity.status(201).body(retorno);

        }

        @PutMapping("/atualizar/{id}")
        public ResponseEntity<Animais> atualizar(
                @RequestBody AnimaisRequestDTO animal, @PathVariable Long id) {


            if (animalRepositorio.existsById(id)) {
               Animais pessoaPersist = new Animais();
                pessoaPersist.setNome(animal.getNome());
                pessoaPersist.setNome(animal.getNome());
                pessoaPersist.setId(id);
                Animais retorno = animalRepositorio.save(pessoaPersist);

                return ResponseEntity.ok(retorno);

            }
            return ResponseEntity.badRequest().body(null);
        }

        @DeleteMapping("/deletar/{id}")
        public ResponseEntity<Void> deletar(
                @PathVariable Long id) {
            if (animalRepositorio.existsById(id)) ;
            animalRepositorio.deleteById(id);

            return ResponseEntity.ok(null);
        }

    }

