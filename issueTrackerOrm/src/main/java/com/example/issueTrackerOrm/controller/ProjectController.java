package com.example.issueTrackerOrm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.issueTrackerOrm.domain.Project;
import com.example.issueTrackerOrm.service.ProjectServiceImpl;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectServiceImpl projimpl;
    @GetMapping("/all")
     List<Project> getallproject(){
        return projimpl.getallproject();
    }
    @PostMapping("/create")
public Project createProject(@RequestBody Project project){
    return projimpl.createProject(project);
}

    @GetMapping("/find/name/{name}")
    public Project findByName(@PathVariable String name){
        return projimpl.findByName(name);
    }
    @GetMapping("/find/id/{projectId}")
    public Project findByProjectId(@PathVariable long projectId){
       return projimpl.findByProjectId(projectId);
    }
  @DeleteMapping("/delete/{projectId}")
    public ResponseEntity<?> deleteProject(@PathVariable long projectId) {
        projimpl.deleteByProjectId(projectId);
        return ResponseEntity.ok("Deleted project with ID: " + projectId);
    }
    @GetMapping("/bugcount/{projectId}")
    public int getBugCount(@PathVariable long projectId) {
        return projimpl.getBugCount(projectId);
    }
    @GetMapping("/all/names")
    public List<String> listAllProjectNames() {
        return projimpl.listAllProjectNames();
    }
    
}
